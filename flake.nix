{
  description = "3DGrowing development environment (NeoForge 1.21.1)";

  inputs.nixpkgs.url = "github:NixOS/nixpkgs/nixos-unstable";

  outputs = { nixpkgs, ... }:
    {
      devShells = nixpkgs.lib.genAttrs [ "x86_64-linux" "aarch64-linux" ] (system:
        let
          pkgs = nixpkgs.legacyPackages.${system};
          graphicsLibs = with pkgs; [
            libglvnd mesa
            libX11 libXext libXcursor libXrandr libXxf86vm libXi libXinerama
            libxkbcommon alsa-lib libpulseaudio flite
          ];
        in
        {
          default = pkgs.mkShell {
            packages = with pkgs; [ jdk21 gradle git ];
            JAVA_HOME = pkgs.jdk21.home;

            shellHook = ''
              export GRADLE_USER_HOME="$PWD/.gradle-user-home"
              export TMPDIR="$GRADLE_USER_HOME/tmp"
              mkdir -p "$TMPDIR"

              # Keep host GPU drivers and LWJGL's native dependencies visible on NixOS.
              export LD_LIBRARY_PATH="/run/opengl-driver/lib:${pkgs.lib.makeLibraryPath graphicsLibs}''${LD_LIBRARY_PATH:+:$LD_LIBRARY_PATH}"
            '';
          };
        });
    };
}
