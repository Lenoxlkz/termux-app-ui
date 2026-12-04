package com.termux.app.ui;

import java.util.Properties;

/**
 * Valores de apariencia por defecto del fork NO OFICIAL (solo UI).
 *
 * Paleta: Catppuccin Mocha (https://github.com/catppuccin/catppuccin, MIT).
 * Estos valores se aplican antes de leer ~/.termux/colors.properties, por lo que la
 * configuracion del usuario siempre tiene prioridad. No se modifica terminal-emulator
 * ni ninguna logica del terminal: se usa la API publica existente
 * {@link com.termux.terminal.TerminalColorScheme#updateWith(Properties)}.
 */
public final class TermuxUiDefaults {

    /** Ruta del asset de la fuente por defecto (JetBrains Mono, OFL-1.1). */
    public static final String FONT_ASSET = "fonts/JetBrainsMono-Regular.ttf";

    private TermuxUiDefaults() {}

    /** Esquema de color por defecto del fork, en el formato que acepta colors.properties. */
    public static Properties terminalColorScheme() {
        Properties p = new Properties();
        p.setProperty("background", "#1e1e2e"); // base
        p.setProperty("foreground", "#cdd6f4"); // text
        p.setProperty("cursor", "#f5e0dc");     // rosewater
        p.setProperty("color0", "#45475a");     // surface1
        p.setProperty("color1", "#f38ba8");     // red
        p.setProperty("color2", "#a6e3a1");     // green
        p.setProperty("color3", "#f9e2af");     // yellow
        p.setProperty("color4", "#89b4fa");     // blue
        p.setProperty("color5", "#f5c2e7");     // pink
        p.setProperty("color6", "#94e2d5");     // teal
        p.setProperty("color7", "#bac2de");     // subtext1
        p.setProperty("color8", "#585b70");     // surface2
        p.setProperty("color9", "#eba0ac");     // maroon
        p.setProperty("color10", "#a6e3a1");    // green
        p.setProperty("color11", "#f9e2af");    // yellow
        p.setProperty("color12", "#74c7ec");    // sapphire
        p.setProperty("color13", "#f5c2e7");    // pink
        p.setProperty("color14", "#89dceb");    // sky
        p.setProperty("color15", "#a6adc8");    // subtext0
        return p;
    }
}
