group = "io.github.kael22"

patches {
    about {
        name = "KYVEM Patches"
        description = "Universal patches for KYVEM apps"
        source = "https://github.com/KaelY22/kyvem-patches"
        author = "KYVEM"
        contact = ""
        website = ""
        license = "GPLv3"
    }
}

tasks {
    build { dependsOn("buildAndroid") }
}
