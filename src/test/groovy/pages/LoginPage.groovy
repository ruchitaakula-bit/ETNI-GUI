package pages

import geb.Page

class LoginPage extends Page {
    static final String DEFAULT_USERNAME = "mithrt"
    static final String DEFAULT_PASSWORD = "abc123"

    // Uses baseUrl from GebConfig.groovy.
    static url = ""

    static at = {
        title?.toLowerCase()?.contains("login") ||
            $("h1, h2, legend").any { it.text()?.toLowerCase()?.contains("login") }
    }

    static content = {
        usernameField { $("#username, input[name='username'], #userId").first() }
        passwordField { $("#password, input[name='password'], #pass").first() }
        loginButton { $("#loginButton, button[type='submit'], input[type='submit']").first() }
    }

    void loginWithDefaultCredentials() {
        usernameField.value(DEFAULT_USERNAME)
        passwordField.value(DEFAULT_PASSWORD)
        loginButton.click()
    }
}
