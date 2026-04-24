import geb.spock.GebSpec
import pages.HomePage

class SmokeSpec extends GebSpec {

    def "home page responds and has title"() {
        when:
        to HomePage

        then:
        at HomePage
        title != null
    }
}
