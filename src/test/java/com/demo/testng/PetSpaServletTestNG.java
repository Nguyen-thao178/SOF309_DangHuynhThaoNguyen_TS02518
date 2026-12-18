package com.demo.testng;

import com.demo.model.PetPackage;
import com.demo.model.User;
import com.demo.repository.DataStore;
import com.demo.service.PackageService;
import com.demo.servlet.*;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import static org.mockito.Mockito.*;
import static org.testng.Assert.*;

public class PetSpaServletTestNG {
    private HttpServletRequest req;
    private HttpServletResponse res;
    private HttpSession session;
    private RequestDispatcher dispatcher;

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        DataStore.getInstance().reset();
        req = mock(HttpServletRequest.class);
        res = mock(HttpServletResponse.class);
        session = mock(HttpSession.class);
        dispatcher = mock(RequestDispatcher.class);
        when(req.getContextPath()).thenReturn("");
        when(req.getRequestDispatcher(anyString())).thenReturn(dispatcher);
    }

    private void param(String name, String value) {
        when(req.getParameter(name)).thenReturn(value);
    }

    private void credentials(String username, String password) {
        param("username", username);
        param("password", password);
    }

    private void register(String confirm) throws Exception {
        credentials("neo", "Test123");
        param("email", "neo@test.vn");
        param("confirmPassword", confirm);
        new RegisterServlet().doPost(req, res);
    }

    private void forwarded(String view) throws Exception {
        verify(req).getRequestDispatcher("/WEB-INF/views/" + view + ".jsp");
        verify(dispatcher).forward(req, res);
    }

    @Test(groups = {"smoke", "regression"})
    public void TC_NG_01() throws Exception {
        new LoginServlet().doGet(req, res);
        forwarded("login");
    }

    @Test(groups = {"smoke", "regression"})
    public void TC_NG_02() throws Exception {
        credentials("admin", "Admin123");
        when(req.getSession(true)).thenReturn(session);
        new LoginServlet().doPost(req, res);
        verify(session).setAttribute(eq("currentUser"), argThat(u -> u instanceof User user && user.getUsername().equals("admin")));
        verify(res).sendRedirect("/packages");
    }

    @Test(groups = {"smoke", "regression"})
    public void TC_NG_03() throws Exception {
        when(req.getSession(false)).thenReturn(session);
        new LogoutServlet().doGet(req, res);
        verify(session).invalidate();
        verify(res).sendRedirect("/login");
    }

    @Test(groups = {"smoke", "regression"})
    public void TC_NG_04() throws Exception {
        register("Test123");
        assertNotNull(DataStore.getInstance().findUserByUsername("neo"));
        verify(res).sendRedirect("/login?registered=true");
    }

    @Test(groups = {"regression"})
    public void TC_NG_05() throws Exception {
        register("Test456");
        verify(req).setAttribute(eq("error"), anyString());
        forwarded("register");
        assertNull(DataStore.getInstance().findUserByUsername("neo"));
    }

    @Test(groups = {"regression"})
    public void TC_NG_06() throws Exception {
        credentials("locked", "Locked123");
        new LoginServlet().doPost(req, res);
        verify(req).setAttribute("error", "Tài khoản đã bị khóa");
        forwarded("login");
    }

    @Test(groups = {"regression"})
    public void TC_NG_07() throws Exception {
        when(req.getSession(false)).thenReturn(session);
        new PackageServlet().doGet(req, res);
        verify(res).sendRedirect("/login");
    }

    @Test(groups = {"regression"})
    public void TC_NG_08() throws Exception {
        param("action", "delete");
        param("id", "1");
        new PackageServlet().doPost(req, res);
        assertNotNull(new PackageService().findById(1), "PK-001 deleted");
        verify(res).sendRedirect("/login");
    }

    @Test(groups = {"regression"})
    public void TC_NG_09() throws Exception {
        when(req.getSession(false)).thenReturn(session);
        when(session.getAttribute("currentUser")).thenReturn(DataStore.getInstance().findUserByUsername("staff"));
        param("keyword", "pk-005");
        new PackageServlet().doGet(req, res);
        verify(req).setAttribute(eq("packages"), argThat(v -> v instanceof java.util.List<?> list
                && list.size() == 1 && list.get(0) instanceof PetPackage p && p.getCode().equals("PK-005")));
        forwarded("packages");
    }
}
