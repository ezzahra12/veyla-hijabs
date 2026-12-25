package com.veyla.hijabs;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

import static org.assertj.core.api.Assertions.assertThat;

class ArchitectureTest {

    @Test
    void verifiesModuleBoundaries() {
        var modules = ApplicationModules.of(VeylaHijabsApplication.class);
        assertThat(modules.stream().map(module -> module.getIdentifier().toString()))
                .containsExactlyInAnyOrder("auth", "utilisateur", "catalogue", "stock", "panier",
                        "commande", "paiement", "favori", "analyse", "recommandation", "common");
        modules.verify();
    }
}
