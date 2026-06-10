package workbridge;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * WorkBridge - Pantalla de Perfil de Usuario
 * Diseñado para NetBeans IDE 24
 * Compatible con Java 11+
 */
public class WorkBridgePerfil extends JFrame {

    // ── Paleta de colores ──────────────────────────────────────────────────
    private static final Color COLOR_SIDEBAR_BG   = new Color(35, 50, 90);
    private static final Color COLOR_SIDEBAR_BTN  = new Color(35, 50, 90);
    private static final Color COLOR_BTN_ACTIVE   = new Color(200, 60, 120);
    private static final Color COLOR_HEADER_BG    = new Color(220, 225, 235);
    private static final Color COLOR_MAIN_BG      = new Color(235, 238, 245);
    private static final Color COLOR_CARD_BG      = Color.WHITE;
    private static final Color COLOR_ACCENT       = new Color(50, 100, 200);
    private static final Color COLOR_TEXT_DARK    = new Color(30, 30, 50);
    private static final Color COLOR_TEXT_GRAY    = new Color(100, 110, 130);
    private static final Color COLOR_TAG_BG       = new Color(50, 100, 200);
    private static final Color COLOR_BANNER_START = new Color(20, 60, 160);
    private static final Color COLOR_BANNER_END   = new Color(80, 150, 220);

    // ── Fuentes ────────────────────────────────────────────────────────────
    private static final Font FONT_LOGO    = new Font("Segoe UI", Font.BOLD, 20);
    private static final Font FONT_SIDEBAR = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font FONT_TITLE   = new Font("Segoe UI", Font.BOLD, 16);
    private static final Font FONT_BODY    = new Font("Segoe UI", Font.PLAIN, 12);
    private static final Font FONT_SMALL   = new Font("Segoe UI", Font.PLAIN, 11);
    private static final Font FONT_NAME    = new Font("Segoe UI", Font.BOLD, 18);
    private static final Font FONT_TAG     = new Font("Segoe UI", Font.BOLD, 11);

    // ── Componentes principales ────────────────────────────────────────────
    private JPanel sidebarPanel;
    private JPanel headerPanel;
    private JPanel mainPanel;
    private JTextField txtBuscar;
    private JProgressBar progressBar;
    private JButton btnActivo;

    public WorkBridgePerfil() {
        initComponents();
    }

    // ══════════════════════════════════════════════════════════════════════
    //  INICIALIZACIÓN PRINCIPAL
    // ══════════════════════════════════════════════════════════════════════
    private void initComponents() {
        setTitle("WorkBridge - Mi Perfil");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 750);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(0, 0));

        add(buildSidebar(), BorderLayout.WEST);
        add(buildCenterPanel(), BorderLayout.CENTER);

        setVisible(true);
    }

    // ══════════════════════════════════════════════════════════════════════
    //  BARRA LATERAL (SIDEBAR)
    // ══════════════════════════════════════════════════════════════════════
    private JPanel buildSidebar() {
        sidebarPanel = new JPanel();
        sidebarPanel.setLayout(new BoxLayout(sidebarPanel, BoxLayout.Y_AXIS));
        sidebarPanel.setBackground(COLOR_SIDEBAR_BG);
        sidebarPanel.setPreferredSize(new Dimension(220, 0));
        sidebarPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        // ── Logo ──
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 18));
        logoPanel.setBackground(COLOR_SIDEBAR_BG);
        logoPanel.setMaximumSize(new Dimension(220, 80));

        JLabel logoIcon = new JLabel("💼") {{ setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28)); }};
        JLabel logoText = new JLabel("<html><span style='color:#FFFFFF;font-size:14pt;font-weight:bold;'>Work<br>Bridge</span></html>");
        logoPanel.add(logoIcon);
        logoPanel.add(logoText);
        sidebarPanel.add(logoPanel);

        JLabel slogan = new JLabel("CONECTAMOS TALENTO, GENERAMOS OPORTUNIDADES");
        slogan.setFont(new Font("Segoe UI", Font.PLAIN, 7));
        slogan.setForeground(new Color(180, 190, 210));
        slogan.setAlignmentX(Component.CENTER_ALIGNMENT);
        slogan.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 5));
        sidebarPanel.add(slogan);

        sidebarPanel.add(Box.createVerticalStrut(5));

        // ── Botones de navegación ──
        String[][] navItems = {
            {"🏠", "Inicio"},
            {"🏢", "Mi Empresa"},
            {"📋", "Mis Vacantes"},
            {"📝", "Mis Postulaciones"},
            {"🤝", "Mis Entrevistas"},
            {"💬", "Comunicaciones"},
            {"🔔", "Notificaciones"},
        };

        JButton[] navBtns = new JButton[navItems.length];
        for (int i = 0; i < navItems.length; i++) {
            final int idx = i;
            navBtns[i] = createNavButton(navItems[i][0], navItems[i][1]);
            navBtns[i].addActionListener(e -> {
                setActiveButton(navBtns[idx]);
                JOptionPane.showMessageDialog(this,
                    "Navegando a: " + navItems[idx][1],
                    "WorkBridge", JOptionPane.INFORMATION_MESSAGE);
            });
            sidebarPanel.add(navBtns[i]);
        }

        // ── Inicio activo por defecto ──
        btnActivo = navBtns[0];
        setActiveButton(navBtns[0]);

        // ── Separador "Sistema" ──
        sidebarPanel.add(Box.createVerticalStrut(15));
        JLabel lblSistema = new JLabel("  Sistema");
        lblSistema.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        lblSistema.setForeground(new Color(150, 160, 185));
        lblSistema.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblSistema.setBorder(BorderFactory.createEmptyBorder(0, 15, 4, 0));
        sidebarPanel.add(lblSistema);

        JButton btnConfig = createNavButton("⚙", "Configuración");
        btnConfig.addActionListener(e -> JOptionPane.showMessageDialog(this,
            "Configuración del sistema", "WorkBridge", JOptionPane.INFORMATION_MESSAGE));
        sidebarPanel.add(btnConfig);

        sidebarPanel.add(Box.createVerticalGlue());

        // ── Footer: usuario logueado ──
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        footerPanel.setBackground(new Color(25, 38, 72));
        footerPanel.setMaximumSize(new Dimension(220, 60));

        JLabel avatarFooter = createCircularLabel("👤", 36);
        JLabel lblEmpresa = new JLabel("<html><b style='color:white;font-size:9pt;'>TechCorp S.A.</b></html>");
        JButton btnSalir = new JButton("↪");
        btnSalir.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 14));
        btnSalir.setBorderPainted(false);
        btnSalir.setContentAreaFilled(false);
        btnSalir.setForeground(Color.WHITE);
        btnSalir.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnSalir.setToolTipText("Cerrar Sesión");
        btnSalir.addActionListener(e -> {
            int r = JOptionPane.showConfirmDialog(this, "¿Cerrar sesión?", "WorkBridge", JOptionPane.YES_NO_OPTION);
            if (r == JOptionPane.YES_OPTION) System.exit(0);
        });

        footerPanel.add(avatarFooter);
        footerPanel.add(lblEmpresa);
        footerPanel.add(btnSalir);
        sidebarPanel.add(footerPanel);

        return sidebarPanel;
    }

    // ══════════════════════════════════════════════════════════════════════
    //  PANEL CENTRAL (HEADER + CONTENIDO)
    // ══════════════════════════════════════════════════════════════════════
    private JPanel buildCenterPanel() {
        JPanel center = new JPanel(new BorderLayout(0, 0));
        center.setBackground(COLOR_MAIN_BG);
        center.add(buildHeader(), BorderLayout.NORTH);

        JScrollPane scrollPane = new JScrollPane(buildMainContent());
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(12);
        center.add(scrollPane, BorderLayout.CENTER);

        return center;
    }

    // ── HEADER ─────────────────────────────────────────────────────────────
    private JPanel buildHeader() {
        headerPanel = new JPanel(new BorderLayout(10, 0));
        headerPanel.setBackground(COLOR_HEADER_BG);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        headerPanel.setPreferredSize(new Dimension(0, 60));

        // Título y fecha
        JPanel leftHeader = new JPanel(new GridLayout(2, 1, 0, 0));
        leftHeader.setOpaque(false);
        JLabel lblMiPerfil = new JLabel("Mi Perfil");
        lblMiPerfil.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblMiPerfil.setForeground(COLOR_TEXT_DARK);
        String fecha = new SimpleDateFormat("EEEE, d 'de' MMMM 'de' yyyy",
            new java.util.Locale("es", "GT")).format(new Date());
        JLabel lblFecha = new JLabel(capitalizar(fecha));
        lblFecha.setFont(FONT_SMALL);
        lblFecha.setForeground(COLOR_TEXT_GRAY);
        leftHeader.add(lblMiPerfil);
        leftHeader.add(lblFecha);
        headerPanel.add(leftHeader, BorderLayout.WEST);

        // Búsqueda + íconos
        JPanel rightHeader = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        rightHeader.setOpaque(false);

        txtBuscar = new JTextField("Buscar Trabajos");
        txtBuscar.setPreferredSize(new Dimension(200, 30));
        txtBuscar.setFont(FONT_BODY);
        txtBuscar.setForeground(COLOR_TEXT_GRAY);
        txtBuscar.setBorder(new RoundedBorder(15, new Color(200, 205, 215)));
        txtBuscar.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (txtBuscar.getText().equals("Buscar Trabajos")) {
                    txtBuscar.setText("");
                    txtBuscar.setForeground(COLOR_TEXT_DARK);
                }
            }
            public void focusLost(FocusEvent e) {
                if (txtBuscar.getText().isEmpty()) {
                    txtBuscar.setText("Buscar Trabajos");
                    txtBuscar.setForeground(COLOR_TEXT_GRAY);
                }
            }
        });

        JButton btnNotif  = createIconButton("🔔", "Notificaciones");
        JButton btnUsuario = createIconButton("👤", "Mi cuenta");

        rightHeader.add(txtBuscar);
        rightHeader.add(btnNotif);
        rightHeader.add(btnUsuario);
        headerPanel.add(rightHeader, BorderLayout.EAST);

        return headerPanel;
    }

    // ── CONTENIDO PRINCIPAL ────────────────────────────────────────────────
    private JPanel buildMainContent() {
        mainPanel = new JPanel(new BorderLayout(12, 12));
        mainPanel.setBackground(COLOR_MAIN_BG);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

        // Columna izquierda: perfil + secciones
        JPanel leftCol = new JPanel();
        leftCol.setLayout(new BoxLayout(leftCol, BoxLayout.Y_AXIS));
        leftCol.setOpaque(false);
        leftCol.add(buildProfileCard());
        leftCol.add(Box.createVerticalStrut(10));
        leftCol.add(buildAcercaDeMi());
        leftCol.add(Box.createVerticalStrut(10));
        leftCol.add(buildMidRow());
        leftCol.add(Box.createVerticalStrut(10));
        leftCol.add(buildSkillsAndCerts());
        leftCol.add(Box.createVerticalStrut(10));
        leftCol.add(buildIdiomasCard());

        // Columna derecha: info rápida
        JPanel rightCol = new JPanel();
        rightCol.setLayout(new BoxLayout(rightCol, BoxLayout.Y_AXIS));
        rightCol.setOpaque(false);
        rightCol.setPreferredSize(new Dimension(215, 0));
        rightCol.add(buildInfoRapida());
        rightCol.add(Box.createVerticalStrut(10));
        rightCol.add(buildVacantesRecomendadas());
        rightCol.add(Box.createVerticalStrut(10));
        rightCol.add(buildEmpresasSugeridas());

        mainPanel.add(leftCol, BorderLayout.CENTER);
        mainPanel.add(rightCol, BorderLayout.EAST);

        return mainPanel;
    }

    // ══════════════════════════════════════════════════════════════════════
    //  TARJETA DE PERFIL
    // ══════════════════════════════════════════════════════════════════════
    private JPanel buildProfileCard() {
        JPanel card = createCard();
        card.setLayout(new BorderLayout());
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));

        // Banner degradado
        JPanel banner = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, COLOR_BANNER_START, getWidth(), 0, COLOR_BANNER_END);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        banner.setLayout(null);
        banner.setPreferredSize(new Dimension(0, 90));

        JButton btnEditarPortada = createSmallButton("✏ Editar Portada");
        btnEditarPortada.setBounds(650, 60, 130, 24);
        btnEditarPortada.addActionListener(e -> JOptionPane.showMessageDialog(this,
            "Función: Editar Portada", "WorkBridge", JOptionPane.INFORMATION_MESSAGE));
        banner.add(btnEditarPortada);

        card.add(banner, BorderLayout.NORTH);

        // Zona de avatar + datos
        JPanel dataPanel = new JPanel(new BorderLayout(10, 0));
        dataPanel.setBackground(COLOR_CARD_BG);
        dataPanel.setBorder(BorderFactory.createEmptyBorder(8, 16, 12, 16));

        // Avatar
        JPanel avatarWrap = new JPanel(null);
        avatarWrap.setOpaque(false);
        avatarWrap.setPreferredSize(new Dimension(80, 80));
        JLabel avatar = new JLabel("👤") {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(200, 210, 230));
                g2.fillOval(0, 0, getWidth() - 1, getHeight() - 1);
                super.paintComponent(g);
            }
        };
        avatar.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        avatar.setHorizontalAlignment(SwingConstants.CENTER);
        avatar.setBounds(0, 0, 70, 70);

        JButton btnCamFoto = new JButton("📷");
        btnCamFoto.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 10));
        btnCamFoto.setBounds(46, 48, 22, 22);
        btnCamFoto.setBorder(new LineBorder(Color.WHITE, 2, true));
        btnCamFoto.setBackground(new Color(80, 120, 200));
        btnCamFoto.setForeground(Color.WHITE);
        btnCamFoto.setFocusPainted(false);
        btnCamFoto.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnCamFoto.addActionListener(e -> JOptionPane.showMessageDialog(this,
            "Función: Cambiar foto de perfil", "WorkBridge", JOptionPane.INFORMATION_MESSAGE));
        avatarWrap.add(avatar);
        avatarWrap.add(btnCamFoto);
        dataPanel.add(avatarWrap, BorderLayout.WEST);

        // Info personal
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false);

        JLabel lblNombre  = new JLabel("Nombre. Usuario");
        lblNombre.setFont(FONT_NAME);
        lblNombre.setForeground(COLOR_TEXT_DARK);

        JLabel lblCarrera = new JLabel("Estudiante de Bachillerato Industrial con Especialidad en Perito en Informática");
        lblCarrera.setFont(FONT_SMALL);
        lblCarrera.setForeground(COLOR_ACCENT);

        JPanel contactRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 2));
        contactRow.setOpaque(false);
        contactRow.add(makeContactLabel("📍", "Guatemala, Guatemala"));
        contactRow.add(makeContactLabel("✉", "Usuario12@gmail.com"));
        contactRow.add(makeContactLabel("📞", "+502 XXXX-XXXX"));

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        btnRow.setOpaque(false);

        JButton btnEditar   = createPrimaryButton("Editar Perfil");
        JButton btnDescargar = createPrimaryButton("Descargar CV");
        JButton btnContactar = createPrimaryButton("Contactar");

        btnEditar.addActionListener(e -> JOptionPane.showMessageDialog(this,
            "Función: Editar Perfil", "WorkBridge", JOptionPane.INFORMATION_MESSAGE));
        btnDescargar.addActionListener(e -> JOptionPane.showMessageDialog(this,
            "Función: Descargar CV", "WorkBridge", JOptionPane.INFORMATION_MESSAGE));
        btnContactar.addActionListener(e -> JOptionPane.showMessageDialog(this,
            "Función: Contactar usuario", "WorkBridge", JOptionPane.INFORMATION_MESSAGE));

        btnRow.add(btnEditar);
        btnRow.add(btnDescargar);
        btnRow.add(btnContactar);

        infoPanel.add(lblNombre);
        infoPanel.add(Box.createVerticalStrut(2));
        infoPanel.add(lblCarrera);
        infoPanel.add(contactRow);
        infoPanel.add(btnRow);

        dataPanel.add(infoPanel, BorderLayout.CENTER);
        card.add(dataPanel, BorderLayout.CENTER);

        return card;
    }

    // ══════════════════════════════════════════════════════════════════════
    //  ACERCA DE MÍ
    // ══════════════════════════════════════════════════════════════════════
    private JPanel buildAcercaDeMi() {
        JPanel card = createCard();
        card.setLayout(new BorderLayout(8, 6));
        card.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));

        JLabel icono = new JLabel("👤  ");
        icono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
        JLabel titulo = new JLabel("Acerca de mí");
        titulo.setFont(FONT_TITLE);
        titulo.setForeground(COLOR_TEXT_DARK);

        JPanel topRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        topRow.setOpaque(false);
        topRow.add(icono);
        topRow.add(titulo);
        card.add(topRow, BorderLayout.NORTH);

        JTextArea txtAcerca = new JTextArea(
            "Estudiante con interés en programación, bases de datos y desarrollo de software. " +
            "Responsable, creativo y con capacidad de trabajo en equipo.");
        txtAcerca.setFont(FONT_BODY);
        txtAcerca.setForeground(COLOR_TEXT_GRAY);
        txtAcerca.setLineWrap(true);
        txtAcerca.setWrapStyleWord(true);
        txtAcerca.setEditable(false);
        txtAcerca.setOpaque(false);
        txtAcerca.setBorder(BorderFactory.createEmptyBorder(4, 0, 0, 0));
        card.add(txtAcerca, BorderLayout.CENTER);

        return card;
    }

    // ══════════════════════════════════════════════════════════════════════
    //  FILA MEDIA: EXPERIENCIA + EDUCACIÓN
    // ══════════════════════════════════════════════════════════════════════
    private JPanel buildMidRow() {
        JPanel row = new JPanel(new GridLayout(1, 2, 10, 0));
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 160));

        // Experiencia Laboral
        JPanel expCard = createCard();
        expCard.setLayout(new BorderLayout());
        expCard.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        JLabel expTitle = new JLabel("Experiencia Laboral");
        expTitle.setFont(FONT_TITLE);
        expTitle.setForeground(COLOR_TEXT_DARK);
        expCard.add(expTitle, BorderLayout.NORTH);

        JTextArea txtExp = new JTextArea(
            "Auxiliar de Soporte Técnico\n" +
            "  · Mantenimiento de equipos\n" +
            "  · Instalación de software\n" +
            "  · Atención a usuarios");
        txtExp.setFont(FONT_BODY);
        txtExp.setForeground(COLOR_TEXT_GRAY);
        txtExp.setEditable(false);
        txtExp.setOpaque(false);
        expCard.add(new JScrollPane(txtExp) {{
            setBorder(BorderFactory.createEmptyBorder());
            setOpaque(false);
            getViewport().setOpaque(false);
        }}, BorderLayout.CENTER);

        // Educación
        JPanel eduCard = createCard();
        eduCard.setLayout(new BorderLayout());
        eduCard.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        JLabel eduTitle = new JLabel("Educación");
        eduTitle.setFont(FONT_TITLE);
        eduTitle.setForeground(COLOR_TEXT_DARK);
        eduCard.add(eduTitle, BorderLayout.NORTH);

        JTextArea txtEdu = new JTextArea(
            "Educación\n" +
            "Instituto Emiliani Somascos\n" +
            "Bachillerato en Ciencias y Letras\n" +
            "con Orientación en Computación\n" +
            "2024 – 2026");
        txtEdu.setFont(FONT_BODY);
        txtEdu.setForeground(COLOR_TEXT_GRAY);
        txtEdu.setEditable(false);
        txtEdu.setOpaque(false);
        eduCard.add(new JScrollPane(txtEdu) {{
            setBorder(BorderFactory.createEmptyBorder());
            setOpaque(false);
            getViewport().setOpaque(false);
        }}, BorderLayout.CENTER);

        row.add(expCard);
        row.add(eduCard);
        return row;
    }

    // ══════════════════════════════════════════════════════════════════════
    //  HABILIDADES + CERTIFICACIONES
    // ══════════════════════════════════════════════════════════════════════
    private JPanel buildSkillsAndCerts() {
        JPanel row = new JPanel(new GridLayout(1, 2, 10, 0));
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));

        // Habilidades
        JPanel skillCard = createCard();
        skillCard.setLayout(new BorderLayout(0, 6));
        skillCard.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        JLabel skillTitle = new JLabel("Habilidades");
        skillTitle.setFont(FONT_TITLE);
        skillTitle.setForeground(COLOR_TEXT_DARK);
        skillCard.add(skillTitle, BorderLayout.NORTH);

        JPanel tagsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 4));
        tagsPanel.setOpaque(false);
        String[] skills = {"Java", "Python", "MySQL", "Microsoft Office", "Trabajo en equipo", "Comunicación Efectiva"};
        for (String s : skills) tagsPanel.add(createTag(s));
        skillCard.add(tagsPanel, BorderLayout.CENTER);

        // Certificaciones
        JPanel certCard = createCard();
        certCard.setLayout(new BorderLayout(0, 6));
        certCard.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        JLabel certTitle = new JLabel("Certificaciones");
        certTitle.setFont(FONT_TITLE);
        certTitle.setForeground(COLOR_TEXT_DARK);
        certCard.add(certTitle, BorderLayout.NORTH);

        JTextArea txtCert = new JTextArea(
            "  · Introducción a Programación\n" +
            "  · Bases de Datos\n" +
            "  · Ofimática");
        txtCert.setFont(FONT_BODY);
        txtCert.setForeground(COLOR_TEXT_GRAY);
        txtCert.setEditable(false);
        txtCert.setOpaque(false);
        certCard.add(new JScrollPane(txtCert) {{
            setBorder(BorderFactory.createEmptyBorder());
            setOpaque(false);
            getViewport().setOpaque(false);
        }}, BorderLayout.CENTER);

        row.add(skillCard);
        row.add(certCard);
        return row;
    }

    // ══════════════════════════════════════════════════════════════════════
    //  IDIOMAS
    // ══════════════════════════════════════════════════════════════════════
    private JPanel buildIdiomasCard() {
        JPanel card = createCard();
        card.setLayout(new BorderLayout(0, 6));
        card.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));

        JLabel titulo = new JLabel("Idiomas");
        titulo.setFont(FONT_TITLE);
        titulo.setForeground(COLOR_TEXT_DARK);
        card.add(titulo, BorderLayout.NORTH);

        JPanel langRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 30, 2));
        langRow.setOpaque(false);

        langRow.add(makeContactLabel("🌐", "Español – Nativo"));
        langRow.add(makeContactLabel("🌐", "Inglés – Intermedio"));
        card.add(langRow, BorderLayout.CENTER);

        return card;
    }

    // ══════════════════════════════════════════════════════════════════════
    //  PANEL DERECHO: INFORMACIÓN RÁPIDA
    // ══════════════════════════════════════════════════════════════════════
    private JPanel buildInfoRapida() {
        JPanel card = createCard();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
        card.setMaximumSize(new Dimension(215, 140));

        JLabel titulo = new JLabel("Información Rápida");
        titulo.setFont(FONT_TITLE);
        titulo.setForeground(COLOR_TEXT_DARK);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(titulo);
        card.add(Box.createVerticalStrut(8));

        JLabel lblPorc = new JLabel("Perfil completado 85%");
        lblPorc.setFont(FONT_BODY);
        lblPorc.setForeground(COLOR_TEXT_GRAY);
        lblPorc.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(lblPorc);
        card.add(Box.createVerticalStrut(4));

        JPanel cvRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        cvRow.setOpaque(false);
        cvRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel lblCv = new JLabel("CV cargado:  ");
        lblCv.setFont(FONT_SMALL);
        lblCv.setForeground(COLOR_TEXT_GRAY);
        progressBar = new JProgressBar(0, 100);
        progressBar.setValue(75);
        progressBar.setPreferredSize(new Dimension(90, 10));
        progressBar.setForeground(COLOR_ACCENT);
        progressBar.setBackground(new Color(210, 215, 225));
        progressBar.setBorderPainted(false);
        cvRow.add(lblCv);
        cvRow.add(progressBar);
        card.add(cvRow);
        card.add(Box.createVerticalStrut(6));

        JLabel lblActualizacion = new JLabel("<html>Última actualización:<br><b>07/06/2026</b></html>");
        lblActualizacion.setFont(FONT_SMALL);
        lblActualizacion.setForeground(COLOR_TEXT_GRAY);
        lblActualizacion.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(lblActualizacion);

        return card;
    }

    // ══════════════════════════════════════════════════════════════════════
    //  VACANTES RECOMENDADAS
    // ══════════════════════════════════════════════════════════════════════
    private JPanel buildVacantesRecomendadas() {
        JPanel card = createCard();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
        card.setMaximumSize(new Dimension(215, 180));

        JLabel titulo = new JLabel("Vacantes recomendadas");
        titulo.setFont(FONT_TITLE);
        titulo.setForeground(COLOR_TEXT_DARK);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(titulo);
        card.add(Box.createVerticalStrut(8));

        String[][] vacantes = {
            {"Desarrollador Junior",   "TechCorp SA · Tiempo completo"},
            {"Soporte Técnico",        "InnovaTech · Medio tiempo"},
            {"Auxiliar de Sistemas",   "Soluciones Digitales GT · Tiempo completo"},
        };

        for (String[] v : vacantes) {
            JLabel cargo = new JLabel(v[0]);
            cargo.setFont(new Font("Segoe UI", Font.BOLD, 11));
            cargo.setForeground(COLOR_ACCENT);
            cargo.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            cargo.setAlignmentX(Component.LEFT_ALIGNMENT);
            cargo.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    JOptionPane.showMessageDialog(WorkBridgePerfil.this,
                        "Ver vacante: " + v[0], "WorkBridge", JOptionPane.INFORMATION_MESSAGE);
                }
            });

            JLabel empresa = new JLabel(v[1]);
            empresa.setFont(FONT_SMALL);
            empresa.setForeground(COLOR_TEXT_GRAY);
            empresa.setAlignmentX(Component.LEFT_ALIGNMENT);

            card.add(cargo);
            card.add(empresa);
            card.add(Box.createVerticalStrut(6));
        }

        card.add(Box.createVerticalStrut(2));
        JButton btnVerTodas = createLinkButton("Ver todas las vacantes");
        btnVerTodas.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnVerTodas.addActionListener(e -> JOptionPane.showMessageDialog(this,
            "Función: Ver todas las vacantes", "WorkBridge", JOptionPane.INFORMATION_MESSAGE));
        card.add(btnVerTodas);

        return card;
    }

    // ══════════════════════════════════════════════════════════════════════
    //  EMPRESAS SUGERIDAS
    // ══════════════════════════════════════════════════════════════════════
    private JPanel buildEmpresasSugeridas() {
        JPanel card = createCard();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
        card.setMaximumSize(new Dimension(215, 180));

        JLabel titulo = new JLabel("Empresas Sugeridas");
        titulo.setFont(FONT_TITLE);
        titulo.setForeground(COLOR_TEXT_DARK);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(titulo);
        card.add(Box.createVerticalStrut(8));

        String[][] empresas = {
            {"TechCorp SA",            "Tecnología, Información y Servicios"},
            {"InnovaTech",             "Desarrollo de Software"},
            {"Soluciones Digitales GT","Servicios de TI y Consultoría"},
        };

        for (String[] em : empresas) {
            JLabel nombre = new JLabel(em[0]);
            nombre.setFont(new Font("Segoe UI", Font.BOLD, 11));
            nombre.setForeground(COLOR_TEXT_DARK);
            nombre.setAlignmentX(Component.LEFT_ALIGNMENT);

            JLabel desc = new JLabel("<html><small>" + em[1] + "</small></html>");
            desc.setFont(FONT_SMALL);
            desc.setForeground(COLOR_TEXT_GRAY);
            desc.setAlignmentX(Component.LEFT_ALIGNMENT);

            card.add(nombre);
            card.add(desc);
            card.add(Box.createVerticalStrut(6));
        }

        card.add(Box.createVerticalStrut(2));
        JButton btnVerMas = createLinkButton("Ver más empresas");
        btnVerMas.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnVerMas.addActionListener(e -> JOptionPane.showMessageDialog(this,
            "Función: Ver más empresas", "WorkBridge", JOptionPane.INFORMATION_MESSAGE));
        card.add(btnVerMas);

        return card;
    }

    // ══════════════════════════════════════════════════════════════════════
    //  MÉTODOS AUXILIARES - FÁBRICA DE COMPONENTES
    // ══════════════════════════════════════════════════════════════════════

    /** Crea una tarjeta (card) con sombra suave. */
    private JPanel createCard() {
        JPanel panel = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // Sombra
                g2.setColor(new Color(0, 0, 0, 18));
                g2.fillRoundRect(3, 3, getWidth() - 3, getHeight() - 3, 12, 12);
                // Fondo
                g2.setColor(COLOR_CARD_BG);
                g2.fillRoundRect(0, 0, getWidth() - 3, getHeight() - 3, 12, 12);
                g2.dispose();
            }
        };
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        return panel;
    }

    /** Botón de la barra lateral. */
    private JButton createNavButton(String icon, String text) {
        JButton btn = new JButton(icon + "  " + text);
        btn.setFont(FONT_SIDEBAR);
        btn.setForeground(new Color(200, 210, 230));
        btn.setBackground(COLOR_SIDEBAR_BTN);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMaximumSize(new Dimension(220, 40));
        btn.setMinimumSize(new Dimension(220, 40));
        btn.setPreferredSize(new Dimension(220, 40));
        btn.setBorder(BorderFactory.createEmptyBorder(6, 18, 6, 6));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                if (btnActivo != btn) {
                    btn.setBackground(new Color(50, 70, 115));
                    btn.setForeground(Color.WHITE);
                }
            }
            public void mouseExited(MouseEvent e) {
                if (btnActivo != btn) {
                    btn.setBackground(COLOR_SIDEBAR_BTN);
                    btn.setForeground(new Color(200, 210, 230));
                }
            }
        });
        return btn;
    }

    private void setActiveButton(JButton btn) {
        if (btnActivo != null) {
            btnActivo.setBackground(COLOR_SIDEBAR_BTN);
            btnActivo.setForeground(new Color(200, 210, 230));
        }
        btnActivo = btn;
        btn.setBackground(COLOR_BTN_ACTIVE);
        btn.setForeground(Color.WHITE);
    }

    /** Botón principal (azul oscuro). */
    private JButton createPrimaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btn.setForeground(Color.WHITE);
        btn.setBackground(COLOR_ACCENT);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(5, 14, 5, 14));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(new Color(30, 70, 160)); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(COLOR_ACCENT); }
        });
        return btn;
    }

    /** Botón pequeño para banner. */
    private JButton createSmallButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 10));
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(0, 0, 0, 100));
        btn.setBorder(new LineBorder(new Color(255, 255, 255, 120), 1, true));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    /** Botón de icono en el header. */
    private JButton createIconButton(String icon, String tooltip) {
        JButton btn = new JButton(icon);
        btn.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16));
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setToolTipText(tooltip);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> JOptionPane.showMessageDialog(this,
            "Función: " + tooltip, "WorkBridge", JOptionPane.INFORMATION_MESSAGE));
        return btn;
    }

    /** Botón de enlace (link). */
    private JButton createLinkButton(String text) {
        JButton btn = new JButton("<html><u>" + text + "</u></html>");
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        btn.setForeground(COLOR_ACCENT);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    /** Etiqueta de contacto con ícono. */
    private JLabel makeContactLabel(String icon, String text) {
        JLabel lbl = new JLabel(icon + " " + text);
        lbl.setFont(FONT_SMALL);
        lbl.setForeground(COLOR_TEXT_GRAY);
        return lbl;
    }

    /** Chip/Tag de habilidad. */
    private JLabel createTag(String text) {
        JLabel tag = new JLabel(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(COLOR_TAG_BG);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        tag.setFont(FONT_TAG);
        tag.setForeground(Color.WHITE);
        tag.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));
        tag.setOpaque(false);
        return tag;
    }

    /** JLabel circular decorativo. */
    private JLabel createCircularLabel(String icon, int size) {
        JLabel lbl = new JLabel(icon) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(50, 80, 140));
                g2.fillOval(0, 0, size, size);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        lbl.setFont(new Font("Segoe UI Emoji", Font.PLAIN, size / 2));
        lbl.setForeground(Color.WHITE);
        lbl.setHorizontalAlignment(SwingConstants.CENTER);
        lbl.setPreferredSize(new Dimension(size, size));
        return lbl;
    }

    private String capitalizar(String s) {
        if (s == null || s.isEmpty()) return s;
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    // ══════════════════════════════════════════════════════════════════════
    //  BORDE REDONDEADO PERSONALIZADO
    // ══════════════════════════════════════════════════════════════════════
    static class RoundedBorder extends AbstractBorder {
        private final int radius;
        private final Color color;
        RoundedBorder(int radius, Color color) {
            this.radius = radius;
            this.color  = color;
        }
        @Override public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.drawRoundRect(x, y, w - 1, h - 1, radius, radius);
            g2.dispose();
        }
        @Override public Insets getBorderInsets(Component c) { return new Insets(4, 10, 4, 10); }
        @Override public Insets getBorderInsets(Component c, Insets i) {
            i.left = i.right = 10; i.top = i.bottom = 4; return i;
        }
    }

    // ══════════════════════════════════════════════════════════════════════
    //  MAIN
    // ══════════════════════════════════════════════════════════════════════
    public static void main(String[] args) {
        // Look and Feel del sistema para mejor integración
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(WorkBridgePerfil::new);
    }
}
