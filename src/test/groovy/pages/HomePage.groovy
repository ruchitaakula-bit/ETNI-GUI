package pages

import geb.Page

class HomePage extends Page {
    static url = "/"

    static at = {
        title?.toLowerCase()?.contains("jsp")
    }
}
