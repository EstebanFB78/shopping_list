package com.estebanfb.shopping_list.utils

fun sugerenciasPorCategoria(nombreCategoria: String): List<String> {

    return when (nombreCategoria.lowercase()) {
// agregue pastas, panaderia y limpieza


        "lácteos", "lacteos" -> listOf(
            "🥛 Leche", "🥛 Leche entera", "🥛 Leche descremada", "🥛 Leche vegetal",
            "🥛 Yogur", "🥛 Yogur bebible", "🥛 Yogur griego",
            "🧀 Queso cremoso", "🧀 Queso fresco", "🧀 Queso rallado",
            "🧀 Queso en fetas", "🧀 Queso parmesano", "🧀 Queso mozzarella",
            "🧈 Manteca", "🥛 Crema", "🧀 Ricota",
            "🍯 Dulce de leche", "🍮 Flan", "🍮 Gelatina", "🍮 Postre lácteo"
        )

        "pastas",  -> listOf(
            "🥟 Tapas de empanadas",
            "🥮 Tapas de pascualina",
            "🍝 Fideos frescos",
            "🍝 Ravioles",
            "🍝 Ñoquis",
            "🍝 Tallarines",
            "🍝 Lasagna",
            "🍝 Sorrentinos",
            "🍝 Capeletis"
        )


        "almacén", "almacen" -> listOf(
            "🍚 Arroz", "🍝 Fideos", "🌾 Harina", "🌾 Harina integral",
            "🍬 Azúcar", "🍬 Azúcar mascabo", "🧂 Sal", "🧂 Pimienta",
            "🫒 Aceite", "🍶 Vinagre", "🍅 Salsa de tomate",
            "🍅 Puré de tomate", "🫘 Lentejas", "🫘 Garbanzos",
            "🫘 Porotos", "🐟 Atún", "🥫 Mayonesa", "🥫 Mostaza",
            "🥫 Ketchup", "🍲 Caldo en cubos",  "🧉 Mate cocido", "🧉 Yerba mate",
            "🍵 Té negro", "🍵 Té verde", "🍵 Té de hierbas",
            "☕ Café molido", "☕ Café instantáneo", "☕ Café en cápsulas",
            "🍫 Cacao en polvo", "🥛 Chocolatada en polvo",
            "🧂 Orégano", "🧂 Provenzal", "🧂 Condimento para pizza",
            "🧂 Ají molido", "🧂 Pimentón", "🧂 Curry",
            "🧂 Comino", "🧂 Pimienta negra", "🧂 Sal fina", "🧂 Sal gruesa",
            "🥣 Copos de maíz", "🥣 Avena", "🥣 Granola",
            "🥣 Cereal de chocolate", "🥣 Cereal multifruta",
            "🍯 Miel", "🍯 Edulcorante líquido", "🍯 Edulcorante en polvo",
            "🍪 Galletitas dulces", "🍪 Galletitas saladas",
            "🍪 Bizcochos", "🍪 Masitas", "🍪 Crackers",
            "🍓 Mermelada de frutilla", "🍑 Mermelada de durazno",
            "🍇 Mermelada de uva", "🍒 Mermelada de frutos rojos",
            "🍯 Dulce de membrillo", "🍯 Dulce de batata"
        )
        "panadería" -> listOf(
            "🍞 Pan lactal grande", "🍞 Pan lactal chico",
            "🥖 Pan francés", "🥖 Pan casero",
            "🌭 Pan de pancho", "🍔 Pan de hamburguesa",
            "🥐 Medialunas", "🥯 Bagel"
        )
        "limpieza" -> listOf(
            "🧹 Limpiador de pisos", "🧴 Desodorante de piso",
            "🧴 Trapó de piso", "🧽 Esponja",
            "🧴 Lavandina", "🧴 Detergente",
            "🧴 Limpiavidrios", "🧴 Limpiador multiuso"
        )


        "bebidas" -> listOf(
            "💧 Agua mineral", "💧 Agua con gas", "🥤 Agua saborizada",
            "🥤 Gaseosa cola", "🥤 Gaseosa lima",
            "🧃 Jugo de naranja", "🧃 Jugo multifruta",
            "🧃 Jugo en polvo", "🍺 Cerveza",
            "🍷 Vino tinto", "🍷 Vino blanco",
            "🍾 Sidra", "⚡ Energizante",
            "🥤 Tónica", "🥤 Soda",
            "🧋 Té frío", "☕ Café frío",
            "🥤 Batido", "🥛 Leche chocolatada",
            "🥛 Bebida vegetal"
        )

        "fiambrería", "fiambreria" -> listOf(
            "🥓 Jamón cocido", "🥓 Jamón crudo",
            "🥓 Salame", "🥓 Mortadela",
            "🥓 Panceta", "🥓 Bondiola",
            "🍗 Pechuga de pavo",
            "🧀 Queso en fetas", "🧀 Queso tybo",
            "🧀 Queso pategrás", "🧀 Queso provolone",
            "🧀 Queso azul", "🧀 Queso mozzarella",
            "🌭 Salchichas", "🌭 Chorizo",
            "🥫 Paté", "🥩 Matambre",
            "🥓 Fiambre surtido",
            "🥓 Lomo ahumado", "🧀 Queso gouda"
        )

        "verdulería", "verduleria" -> listOf(
            "🍅 Tomate", "🥔 Papa", "🍠 Batata",
            "🧅 Cebolla", "🧅 Cebolla morada",
            "🥕 Zanahoria", "🥬 Lechuga",
            "🥬 Rúcula", "🥬 Acelga", "🥬 Espinaca",
            "🎃 Zapallo", "🥒 Zapallito",
            "🍆 Berenjena", "🥒 Pepino",
            "🫑 Pimiento rojo", "🫑 Pimiento verde",
            "🫑 Pimiento amarillo",
            "🧄 Ajo", "🌽 Choclo", "🥦 Brócoli"
        )
        "perfumería", "perfumeria" -> listOf(
            "🧴 Shampoo", "🧴 Acondicionador",
            "🧼 Jabón", "🧼 Jabón líquido",
            "🧴 Desodorante", "🧴 Crema corporal",
            "🧴 Crema facial", "🪥 Pasta dental",
            "🪥 Cepillo de dientes", "🧴 Enjuague bucal",
            "🧻 Papel higiénico", "🧻 Toallitas húmedas",
            "🌸 Toallas femeninas",  "🌸 Tampones",
            "☁️ Algodón", "🧴 Alcohol",
            "🧴 Gel antibacterial",
            "🧴 Gel",
            "🌸 Perfume", "🪒 Crema de afeitar",
            "🪒 Máquina de afeitar",
            "☁️  Hisopos"
        )

        "electro" -> listOf(
            "🔋 Pilas AA", "🔋 Pilas AAA",
            "🔋 Baterías", "🔌 Cargador",
            "🔌 Cable USB", "🔌 Cable HDMI",
            "🔌 Alargue", "🔌 Zapatilla eléctrica",
            "💡 Lámpara LED", "💡 Foco",
            "🔦 Linterna", "🎧 Auriculares",
            "🔊 Parlante bluetooth",
            "🖱 Mouse", "⌨️ Teclado",
            "🔋 Cargador portátil",
            "🔌 Adaptador", "🔌 Enchufe",
            "🔌 Regleta", "💡 Bombilla LED"
        )

        // ---------------- FARMACIA

        "analgésicos", "analgesicos" -> listOf(
            "💊 Paracetamol", "💊 Ibuprofeno",
            "💊 Aspirina", "💊 Diclofenac",
            "💊 Naproxeno", "🤧 Antigripal",
            "💊 Pastillas garganta",
            "💉 Spray garganta",
                       "🧴 Gel antiinflamatorio",
            "🧴 Crema antiinflamatoria",
            "🧒 Analgésico infantil",
            "🧒 Paracetamol infantil",
            "🧒 Ibuprofeno infantil",
            "💊 Analgésico rápido",
            "💊 Pastillas dolor muscular",
            "💊 Calmante",
            "🤕 Dolor de cabeza",
            "💪 Dolor muscular",
            "🌡 Antifebril",
            "💊 Tabletas analgésicas"
        )

        "higiene" -> listOf(
            "🧴 Alcohol", "🧴 Alcohol en gel",
            "🧻 Algodón", "🩹 Gasas",
            "🩹 Apósito adhesivo", "🧴 Agua oxigenada",
            "🧴 Desinfectante", "🧼 Jabón antibacterial",
            "🧻 Toallitas húmedas",
            "🌡 Termómetro",
            "😷 Barbijos", "🧤 Guantes descartables",
            "🧴 Spray desinfectante",
            "🧴 Gel antibacterial",
            "🧻 Papel higiénico",
            "🤧 Pañuelos descartables",
            "🧴 Desinfectante manos",
            "🩹 Gasas estériles",
            "🩹 Cinta médica",
            "🩸 Toallas sanitarias",
            "☁️ Algodón",
            "☁️  Hisopos"
        )

        "ortopedia" -> listOf(
            "🦵 Rodillera", "🦶 Tobillera",
            "✋ Muñequera", "🦴 Faja lumbar",
            "💪 Coderas", "🦯 Bastón",
            "🦶 Plantillas ortopédicas",
            "🦴 Collar cervical",
            "🦴 Cabestrillo",
            "❄️ Compresa fría",
            "🔥 Compresa caliente",
            "🩹 Venda elástica",
            "🦴 Férula dedo",
            "🦴 Férula muñeca",
            "🛏 Almohadilla cervical",
            "🦴 Soporte lumbar",
            "🧍 Corrector postura",
            "🩹 Cinta kinesiológica",
            "🦶 Plantillas gel",
            "🦵 Protector rodilla"
        )
        "bebés", "bebes" -> listOf(
            "👶 Pañales", "👶 Pañales recién nacido",
            "🧻 Toallitas húmedas bebé",
            "🧴 Talco bebé",
            "🧴 Crema pañal",
            "🧴 Shampoo bebé",
            "🧼 Jabón bebé",
            "🍼 Leche maternizada",
            "🍼 Mamadera", "🍼 Chupete",
            "🧣 Babero", "🧴 Aceite bebé",
            "🧽 Esponja bebé",
            "🌡 Termómetro bebé",
            "🧴 Gel encías bebé",
            "🌸 Colonia bebé",
            "🪥 Cepillo bebé",
            "✂️ Corta uñas bebé",
            "🧴 Vaselina bebé",
            "🧴 Protector pañal"
        )
        "dermocosmética", "dermocosmetica" -> listOf(
            "🧴 Crema hidratante",
            "🧴 Crema antiarrugas",
            "☀️ Protector solar",
            "☀️ Protector solar facial",
            "🧼 Gel limpiador facial",
            "💧 Agua micelar",
            "🧴 Serum facial",
            "🧴 Crema contorno ojos",
            "🧴 Crema manos",
            "🧴 Crema pies",
            "💄 Bálsamo labial",
            "🧼 Exfoliante facial",
            "🧴 Crema corporal",
            "🧴 Loción corporal",
            "🧖 Mascarilla facial",
            "🧴 Tónico facial",
            "🧴 Crema reparadora",
            "🧴 Crema nutritiva",
            "🌿 Gel aloe vera",
            "🧴 Crema piel sensible"
        )
        "vitaminas" -> listOf(
            "💊 Vitamina C", "💊 Vitamina D",
            "💊 Multivitamínico",
            "💊 Magnesio",
            "💊 Calcio",
            "💊 Hierro",
            "💊 Zinc",
            "🐟 Omega 3",
            "💊 Complejo B",
            "💊 Vitamina A",
            "💊 Vitamina E",
            "⚡ Suplemento energía",
            "🛡 Suplemento inmunidad",
            "🏋️ Suplemento deportivo",
            "👶 Vitamina niños",
            "🧑 Vitamina adultos",
            "💇 Suplemento cabello",
            "✨ Suplemento piel",
            "🦴 Suplemento huesos",
            "🧠 Suplemento memoria"
        )
// ---------------- OBRA

        "áridos", "aridos" -> listOf(
            "🏖 Arena",
            "🏖 Arena fina",
            "🏖 Arena gruesa",
            "🪨 Piedra partida",
            "🪨 Cascote",
            "🪨 Polvo de piedra"
        )
        "herrería", "herreria" -> listOf(
            "🔩 Varilla del 6",
            "🔩 Varilla del 8",
            "🔩 Varilla del 10",
            "🔩 Varilla del 12",
            "🧱 Malla 4.2",
            "🧱 Malla 5.5",
            "🧱 Malla 6",
            "🪢 Alambre de atar"
        )

        "ladrillos" -> listOf(
            "🧱 Ladrillo común",
            "🧱 Ladrillo hueco 8",
            "🧱 Ladrillo hueco 12",
            "🧱 Ladrillo hueco 18",
            "🧱 Bloque de hormigón"
        )

        "materiales" -> listOf(
            "🏗 Cemento",
            "🏗 Cal",
            "🏗 Mortero"
        )
        "cerámicos", "ceramicos" -> listOf(
            "🧱 Cerámicos piso",
            "🧱 Cerámicos pared",
            "🧱 Azulejos",
            "🧱 Porcelanato",
            "🧱 Cerámica antideslizante",
            "🧱 Guardas cerámicas",
            "🪣 Pastina",
            "📏 Niveladores de cerámica"
        )

        "revestimientos" -> listOf(
            "🧱 Revestimiento plástico",
            "🧱 Revestimiento texturado",
            "🧱 Revestimiento cementicio",
            "🧱 Revestimiento acrílico",
            "🧱 Placas antihumedad",
            "🧱 Panel PVC",
            "🪨 Revestimiento piedra",
            "🪵 Revestimiento madera"
        )

        "yesería", "yeseria" -> listOf(
            "🏗 Yeso",
            "🏗 Yeso rápido",
            "🧱 Placa de yeso",
            "🧱 Durlock",
            "🪣 Masilla para juntas",
            "📦 Cinta para juntas",
            "🔩 Perfil montante",
            "🔩 Perfil solera"
        )

        // ---------------- FERRETERIA

        "herramientas" -> listOf(
            "🔨 Martillo","🪛 Destornillador plano","🪛 Destornillador phillips",
            "🔧 Llave inglesa","🔧 Pinza","🔧 Alicate","🔧 Llave allen","🪚 Sierra",
            "📏 Cinta métrica","📏 Nivel","🔩 Taladro","🪛 Brocas","🧰 Caja herramientas",
            "🔧 Llave tubo","🔧 Llave ajustable","✂️ Cúter","🪛 Lima","🪣 Espátula",
            "🔧 Llave crique","🧰 Juego destornilladores"
        )
        "electricidad" -> listOf(
            "🔌 Cable eléctrico","🔌 Enchufe","🔘 Interruptor","🔌 Tomacorriente",
            "💡 Foco","💡 Lámpara LED","💡 Portalámpara","🔌 Alargue","🔌 Zapatilla eléctrica",
            "⚡ Disyuntor","⚡ Térmica","🧰 Cinta aisladora","🪛 Buscapolo","📦 Canaleta",
            "🔌 Regleta","⚡ Transformador","🔌 Cable prolongador","🔌 Conector",
            "📦 Caja eléctrica","💡 Portalámparas"
        )

        "pintura" -> listOf(
            "🎨 Pintura blanca","🎨 Pintura látex","🎨 Pintura esmalte",
            "🧴 Rodillo","🖌 Pincel","🖌 Brocha","🪣 Bandeja pintura",
            "📏 Cinta pintor","🪵 Lija","🧴 Sellador","🧴 Enduido","🪣 Espátula pintura",
            "🧴 Diluyente","🧴 Removedor pintura","🪵 Protector madera",
            "🪵 Barniz","🎨 Pintura aerosol","🧴 Imprimación","🪣 Masilla","🧤 Guantes pintura"
        )

        "plomería", "plomeria" -> listOf(
            "🚰 Caño PVC","🚰 Codo PVC","🚰 Tee PVC","🚰 Llave paso",
            "🚿 Grifería","🚰 Sifón","🚿 Manguera","🧴 Sellador roscas",
            "🧰 Cinta teflón","⚙️ Bomba agua","🛢 Tanque agua",
            "🚰 Conector caño","🔩 Abrazadera","🚰 Válvula agua",
            "🔧 Llave inglesa plomería","🚰 Desagüe","🚰 Trampa sifónica",
            "🚰 Tapón caño","🚰 Adaptador caño","🧱 Rejilla desagüe"
        )
        "tornillería", "tornilleria" -> listOf(
            "🔩 Tornillo madera","🔩 Tornillo metal","🔩 Tornillo autoperforante",
            "🔩 Tornillo drywall","🔩 Tornillo cabeza plana",
            "🔩 Tuerca","🔩 Arandela","🔩 Bulón","🧱 Tarugo plástico",
            "🧱 Tarugo nylon","📌 Clavo","📌 Clavo acero","📌 Clavo hormigón",
            "🔩 Tornillo allen","🔩 Tornillo hexagonal","🔩 Tornillo rosca fina",
            "🔩 Tornillo rosca gruesa","🔩 Tornillo acero inoxidable",
            "🔩 Tornillo galvanizado","🔩 Tornillo cabeza estrella"
        )

        "jardín", "jardin" -> listOf(
            "🪏 Pala","🍂 Rastrillo","✂️ Tijera podar","🚿 Manguera jardín",
            "🪣 Regadera","🪴 Maceta","🌱 Tierra fértil","🌿 Abono",
            "🌿 Fertilizante","🌱 Semillas","🧤 Guantes jardín",
            "⚙️ Cortacésped","⚙️ Bordeadora","💦 Aspersor","🪴 Maceta plástico",
            "🪴 Maceta cerámica","🌱 Tierra negra","♻️ Compost","🪏 Pala chica","🧹 Escoba jardín"
        )
        // ---------------- OTROS

        "general", "otros" -> listOf(
            "🛍 Bolsa","📎 Cinta adhesiva","🧴 Pegamento","✂️ Tijera","📄 Papel",
            "📓 Cuaderno","🖊 Lapicera","🖍 Marcador","🔋 Pilas","🔋 Baterías",
            "🔦 Linterna","📦 Caja organizadora","🗑 Bolsa basura","🪢 Cuerda",
            "🪝 Gancho","📎 Clip","🏷 Etiqueta","✉️ Sobre","📁 Carpeta","📏 Regla"
        )

        ///---------------- Librería
        "cuadernos" -> listOf(
            "📓 Cuaderno tapa blanda",
            "📓 Cuaderno tapa dura",
            "📓 Cuaderno universitario",
            "📓 Cuaderno espiral",
            "📓 Cuaderno cuadriculado",
            "📓 Cuaderno rayado",
            "📓 Cuaderno liso",
            "🗒 Anotador",
            "📔 Agenda",
            "📒 Libreta"
        )
        "escritura" -> listOf(
            "🖊 Lapicera",
            "✏️ Lápiz negro",
            "✏️ Lápiz mecánico",
            "✏️ Portaminas",
            "🖍 Marcador",
            "🖍 Marcador permanente",
            "🖍 Resaltador",
            "🧴 Corrector líquido",
            "📎 Corrector cinta",
            "🖊 Repuesto tinta"
        )
        "dibujo" -> listOf(
            "🎨 Lápices de colores",
            "🖍 Crayones",
            "🖍 Fibras",
            "🖍 Marcadores escolares",
            "🎨 Marcadores artísticos",
            "🎨 Acuarelas",
            "🎨 Temperas",
            "🖌 Pinceles",
            "📄 Block de dibujo",
            "✏️ Carboncillo"
        )
        "papel" -> listOf(
            "📄 Resma A4",
            "📄 Resma oficio",
            "📄 Hojas rayadas",
            "📄 Hojas cuadriculadas",
            "🎨 Papel glacé",
            "🟥 Cartulina",
            "📦 Cartón",
            "🎨 Papel crepé",
            "📜 Papel afiche",
            "📄 Papel vegetal"
        )
        "oficina" -> listOf(
            "📎 Abrochadora",
            "📎 Broches",
            "🕳 Perforadora",
            "📎 Clips",
            "🪢 Bandas elásticas",
            "📁 Carpetas",
            "📄 Folios",
            "📑 Separadores",
            "📚 Bibliorato",
            "📂 Porta documentos"
        )
        "escolar" -> listOf(
            "📏 Regla",
            "📐 Escuadra",
            "📐 Transportador",
            "🧭 Compás",
            "✂️ Tijera escolar",
            "🪛 Sacapuntas",
            "🧽 Goma de borrar",
            "🎒 Mochila",
            "🧰 Cartuchera",
            "🏷 Etiqueta escolar"
        )
        else -> emptyList()
    }
}