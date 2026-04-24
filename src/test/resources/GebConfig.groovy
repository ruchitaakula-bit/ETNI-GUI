baseUrl = "https://etni-webgui.ebiz.verizon.com/Etni/Sts1/etni/ui/EtniMainWorkspace.agt" // Default

environments {
    sts1 {
        baseUrl = "https://etni-webgui.ebiz.verizon.com/Etni/Sts1/etni/ui/EtniMainWorkspace.agt"
    }
    sts2 {
        baseUrl = "https://etni-webgui.ebiz.verizon.com/Etni/Sts2/etni/ui/EtniLogin.agt"
    }
    sts3 {
        baseUrl = "https://etni-webgui.ebiz.verizon.com/Etni/Sts3/etni/ui/EtniLogin.agt"
    }
}

waiting {
    timeout = 10
    retryInterval = 0.5
}
