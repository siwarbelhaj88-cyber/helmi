/** package net.thevpc.samples.springnuts;

import net.thevpc.nuts.app.NAppDefinition;
import net.thevpc.nuts.app.NAppRunner;
import net.thevpc.nuts.core.NWorkspace;
import net.thevpc.nuts.io.NPrintStream;
import net.thevpc.nuts.text.NMsg;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@NAppDefinition
@SpringBootApplication
public class SpringNutsApplication  {
    @Autowired
    private NWorkspace workspace;
    @Autowired
    private NPrintStream out;

    public static void main(String[] args) {
        SpringApplication.run(SpringNutsApplication.class, args);
    }

    @NAppRunner
    public void run() {
        out.println("Hello ##Nuts## World!...");
        out.println(NMsg.ofC("we are running Nuts %s %s %s %s %s %s",
                workspace.getRuntimeId().getVersion(),
                workspace.getPlatform(),
                workspace.getOs(),
                workspace.getOsDist(),
                workspace.getArch(),
                workspace.getDesktopEnvironment()
        ));
    }
}
**/
package net.thevpc.samples.springnuts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
        "net.thevpc.samples.springnuts.core",
        "net.thevpc.samples.springnuts.modulea",
        "net.thevpc.samples.springnuts.helm"
})
public class SpringNutsApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringNutsApplication.class, args);
    }
}