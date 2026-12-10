package com.example.data

import com.example.model.Difficulty
import com.example.model.QuizCategory
import com.example.model.QuizQuestion
import kotlin.random.Random

object QuestionBank {

    const val QUESTIONS_PER_GAME = 10

    val allQuestions: List<QuizQuestion> = listOf(
        // ===================== HISTOIRE (12 questions) =====================
        QuizQuestion(
            id = 1,
            category = QuizCategory.HISTORY,
            difficulty = Difficulty.EASY,
            question = "En quelle année a eu lieu la prise de la Bastille, événement majeur de la Révolution française ?",
            options = listOf("1789", "1776", "1799", "1815"),
            correctIndex = 0,
            explanation = "La prise de la Bastille s'est déroulée le 14 juillet 1789 à Paris. Elle marque symboliquement la chute de l'absolutisme royal en France."
        ),
        QuizQuestion(
            id = 2,
            category = QuizCategory.HISTORY,
            difficulty = Difficulty.EASY,
            question = "Quel navigateur génois a atteint les Amériques en 1492 pour le compte de l'Espagne ?",
            options = listOf("Christophe Colomb", "Vasco de Gama", "Fernand de Magellan", "Jacques Cartier"),
            correctIndex = 0,
            explanation = "Christophe Colomb a débarqué aux Bahamas le 12 octobre 1492 alors qu'il cherchait une route maritime vers l'Asie par l'ouest."
        ),
        QuizQuestion(
            id = 3,
            category = QuizCategory.HISTORY,
            difficulty = Difficulty.EASY,
            question = "Quel empereur romain a donné son nom au mois de juillet ?",
            options = listOf("Jules César", "Auguste", "Néron", "Marc Aurèle"),
            correctIndex = 0,
            explanation = "Le mois de juillet (Julius) a été nommé en hommage à Jules César, qui avait réformé le calendrier romain en 46 av. J.-C."
        ),
        QuizQuestion(
            id = 4,
            category = QuizCategory.HISTORY,
            difficulty = Difficulty.EASY,
            question = "Quelle civilisation antique a bâti la cité de Machu Picchu dans les Andes ?",
            options = listOf("Les Incas", "Les Mayas", "Les Aztèques", "Les Olmèques"),
            correctIndex = 0,
            explanation = "Machu Picchu a été édifié au XVe siècle par l'Empire inca sous le règne de Pachacutec, perché à plus de 2 400 mètres d'altitude."
        ),
        QuizQuestion(
            id = 5,
            category = QuizCategory.HISTORY,
            difficulty = Difficulty.MEDIUM,
            question = "Quel traité signé en 1919 a officiellement mis fin à la Première Guerre mondiale avec l'Allemagne ?",
            options = listOf("Le traité de Versailles", "Le traité de Tordesillas", "Le traité de Maastricht", "Le traité de Westphalie"),
            correctIndex = 0,
            explanation = "Signé le 28 juin 1919 dans la galerie des Glaces du château de Versailles, ce traité a redessiné les frontières européennes."
        ),
        QuizQuestion(
            id = 6,
            category = QuizCategory.HISTORY,
            difficulty = Difficulty.MEDIUM,
            question = "Qui fut la première femme à obtenir un prix Nobel en 1903 ?",
            options = listOf("Marie Curie", "Rosalind Franklin", "Ada Lovelace", "Simone Veil"),
            correctIndex = 0,
            explanation = "Marie Curie reçut le prix Nobel de physique en 1903 avec Pierre Curie et Henri Becquerel pour leurs recherches sur les radiations."
        ),
        QuizQuestion(
            id = 7,
            category = QuizCategory.HISTORY,
            difficulty = Difficulty.MEDIUM,
            question = "Quelle route commerciale millénaire reliait la Chine au bassin méditerranéen ?",
            options = listOf("La route de la soie", "La route de l'encens", "La route de l'ambre", "La route des épices"),
            correctIndex = 0,
            explanation = "La route de la soie permettait d'échanger tissus précieux, épices, papier et savoirs entre l'Extrême-Orient et l'Europe."
        ),
        QuizQuestion(
            id = 8,
            category = QuizCategory.HISTORY,
            difficulty = Difficulty.MEDIUM,
            question = "En quelle année le mur de Berlin est-il tombé ?",
            options = listOf("1989", "1985", "1991", "1979"),
            correctIndex = 0,
            explanation = "Dans la nuit du 9 novembre 1989, la chute du mur de Berlin a ouvert la voie à la réunification allemande et à la fin de la guerre froide."
        ),
        QuizQuestion(
            id = 9,
            category = QuizCategory.HISTORY,
            difficulty = Difficulty.HARD,
            question = "Quel roi de Babylone est célèbre pour avoir fait graver l'un des plus anciens codes de lois sur une stèle ?",
            options = listOf("Hammourabi", "Nabuchodonosor II", "Sargon d'Akkad", "Cyrus le Grand"),
            correctIndex = 0,
            explanation = "Le Code d'Hammourabi, daté d'environ 1750 av. J.-C., rassemble 282 lois gravées en écriture cunéiforme sur une stèle de basalte."
        ),
        QuizQuestion(
            id = 10,
            category = QuizCategory.HISTORY,
            difficulty = Difficulty.HARD,
            question = "Quelle bataille de 732 a opposé les forces de Charles Martel à l'armée omeyyade ?",
            options = listOf("La bataille de Poitiers", "La bataille de Bouvines", "La bataille d'Azincourt", "La bataille de Marignan"),
            correctIndex = 0,
            explanation = "La bataille de Poitiers en octobre 732 marqua un coup d'arrêt à l'avancée des troupes omeyyades au nord des Pyrénées."
        ),
        QuizQuestion(
            id = 11,
            category = QuizCategory.HISTORY,
            difficulty = Difficulty.HARD,
            question = "En quelle année la Déclaration universelle des droits de l'homme a-t-elle été adoptée par l'ONU ?",
            options = listOf("1948", "1945", "1951", "1958"),
            correctIndex = 0,
            explanation = "Adoptée le 10 décembre 1948 au palais de Chaillot à Paris, elle constitue le premier texte mondial affirmant les droits fondamentaux."
        ),
        QuizQuestion(
            id = 12,
            category = QuizCategory.HISTORY,
            difficulty = Difficulty.HARD,
            question = "Quel souverain a fondé la dynastie carolingienne au VIIIe siècle avant son fils Charlemagne ?",
            options = listOf("Pépin le Bref", "Clovis Ier", "Hugues Capet", "Louis le Pieux"),
            correctIndex = 0,
            explanation = "Pépin le Bref fut sacré roi des Francs en 751, succédant à la dynastie mérovingienne et préparant l'essor de l'Empire carolingien."
        ),

        // ===================== GÉOGRAPHIE (12 questions) =====================
        QuizQuestion(
            id = 13,
            category = QuizCategory.GEOGRAPHY,
            difficulty = Difficulty.EASY,
            question = "Quel est le plus grand océan de la planète Terre ?",
            options = listOf("L'océan Pacifique", "L'océan Atlantique", "L'océan Indien", "L'océan Arctique"),
            correctIndex = 0,
            explanation = "L'océan Pacifique couvre environ un tiers de la surface terrestre, soit plus de 165 millions de kilomètres carrés."
        ),
        QuizQuestion(
            id = 14,
            category = QuizCategory.GEOGRAPHY,
            difficulty = Difficulty.EASY,
            question = "Quelle est la capitale du Canada ?",
            options = listOf("Ottawa", "Toronto", "Montréal", "Vancouver"),
            correctIndex = 0,
            explanation = "Bien que Toronto et Montréal soient plus peuplées, Ottawa est la capitale fédérale du Canada depuis 1857."
        ),
        QuizQuestion(
            id = 15,
            category = QuizCategory.GEOGRAPHY,
            difficulty = Difficulty.EASY,
            question = "Sur quel continent se trouve le désert de l'Atacama ?",
            options = listOf("L'Amérique du Sud", "L'Afrique", "L'Asie", "L'Océanie"),
            correctIndex = 0,
            explanation = "Situé principalement au nord du Chili, le désert de l'Atacama est considéré comme le désert non polaire le plus aride du monde."
        ),
        QuizQuestion(
            id = 16,
            category = QuizCategory.GEOGRAPHY,
            difficulty = Difficulty.EASY,
            question = "Quel fleuve traverse la ville de Londres ?",
            options = listOf("La Tamise", "La Seine", "Le Rhin", "Le Danube"),
            correctIndex = 0,
            explanation = "Longue de 346 km, la Tamise traverse le sud de l'Angleterre et passe au cœur de Londres avant de se jeter dans la mer du Nord."
        ),
        QuizQuestion(
            id = 17,
            category = QuizCategory.GEOGRAPHY,
            difficulty = Difficulty.MEDIUM,
            question = "Quel pays possède le plus grand nombre d'îles au monde ?",
            options = listOf("La Suède", "L'Indonésie", "Les Philippines", "Le Japon"),
            correctIndex = 0,
            explanation = "La Suède recense plus de 267 000 îles, devant la Norvège et la Finlande, même si seule une faible fraction est habitée."
        ),
        QuizQuestion(
            id = 18,
            category = QuizCategory.GEOGRAPHY,
            difficulty = Difficulty.MEDIUM,
            question = "Quelle chaîne de montagnes sépare naturellement l'Europe de l'Asie ?",
            options = listOf("L'Oural", "Le Caucase", "Les Carpates", "L'Altaï"),
            correctIndex = 0,
            explanation = "S'étirant sur environ 2 500 km du nord au sud en Russie, la chaîne de l'Oural forme la frontière géographique classique entre Europe et Asie."
        ),
        QuizQuestion(
            id = 19,
            category = QuizCategory.GEOGRAPHY,
            difficulty = Difficulty.MEDIUM,
            question = "Quel détroit relie la mer Méditerranée à l'océan Atlantique ?",
            options = listOf("Le détroit de Gibraltar", "Le détroit d'Ormuz", "Le détroit du Bosphore", "Le détroit de Béring"),
            correctIndex = 0,
            explanation = "Large d'à peine 14 km à son point le plus étroit, le détroit de Gibraltar sépare l'Espagne du Maroc."
        ),
        QuizQuestion(
            id = 20,
            category = QuizCategory.GEOGRAPHY,
            difficulty = Difficulty.MEDIUM,
            question = "Quelle est la capitale de l'Australie ?",
            options = listOf("Canberra", "Sydney", "Melbourne", "Brisbane"),
            correctIndex = 0,
            explanation = "Canberra a été créée en 1913 comme compromis entre Sydney et Melbourne, les deux plus grandes métropoles australiennes."
        ),
        QuizQuestion(
            id = 21,
            category = QuizCategory.GEOGRAPHY,
            difficulty = Difficulty.HARD,
            question = "Quel lac d'Asie centrale et de Sibérie est le lac le plus profond du monde ?",
            options = listOf("Le lac Baïkal", "Le lac Tanganyika", "Le lac Supérieur", "La mer Caspienne"),
            correctIndex = 0,
            explanation = "Le lac Baïkal, en Russie, atteint 1 642 mètres de profondeur et renferme près de 20 % de l'eau douce liquide de surface de la Terre."
        ),
        QuizQuestion(
            id = 22,
            category = QuizCategory.GEOGRAPHY,
            difficulty = Difficulty.HARD,
            question = "Quel État d'Amérique du Sud partage une frontière terrestre avec la France ?",
            options = listOf("Le Brésil", "L'Argentine", "La Colombie", "Le Pérou"),
            correctIndex = 0,
            explanation = "Grâce à la Guyane française, la France partage sa plus longue frontière terrestre avec le Brésil sur plus de 730 km."
        ),
        QuizQuestion(
            id = 23,
            category = QuizCategory.GEOGRAPHY,
            difficulty = Difficulty.HARD,
            question = "Quelle est la capitale du Kazakhstan depuis 1997 (brièvement renommée Nour-Soultan) ?",
            options = listOf("Astana", "Almaty", "Tachkent", "Bichkek"),
            correctIndex = 0,
            explanation = "Astana a remplacé Almaty comme capitale du Kazakhstan en 1997 et a retrouvé son nom d'Astana en 2022."
        ),
        QuizQuestion(
            id = 24,
            category = QuizCategory.GEOGRAPHY,
            difficulty = Difficulty.HARD,
            question = "Quel pays enclavé est entièrement entouré par l'Afrique du Sud ?",
            options = listOf("Le Lesotho", "L'Eswatini", "Le Botswana", "Le Malawi"),
            correctIndex = 0,
            explanation = "Le Lesotho est un royaume montagneux entièrement enclavé au sein du territoire sud-africain."
        ),

        // ===================== SCIENCES (12 questions) =====================
        QuizQuestion(
            id = 25,
            category = QuizCategory.SCIENCE,
            difficulty = Difficulty.EASY,
            question = "Quel gaz est indispensable à la respiration humaine dans l'atmosphère ?",
            options = listOf("Le dioxygène", "Le diazote", "Le dioxyde de carbone", "L'hélium"),
            correctIndex = 0,
            explanation = "Le dioxygène (O₂) représente environ 21 % de l'air et permet aux cellules de produire de l'énergie."
        ),
        QuizQuestion(
            id = 26,
            category = QuizCategory.SCIENCE,
            difficulty = Difficulty.EASY,
            question = "Quelle planète du Système solaire est surnommée la « planète rouge » ?",
            options = listOf("Mars", "Vénus", "Jupiter", "Mercure"),
            correctIndex = 0,
            explanation = "Mars doit sa teinte rougeâtre à la forte présence d'oxyde de fer (rouille) dans les poussières et roches de sa surface."
        ),
        QuizQuestion(
            id = 27,
            category = QuizCategory.SCIENCE,
            difficulty = Difficulty.EASY,
            question = "Quel est le symbole chimique de l'or dans le tableau périodique ?",
            options = listOf("Au", "Ag", "Or", "Fe"),
            correctIndex = 0,
            explanation = "Le symbole Au provient du mot latin « aurum », qui signifie or, tandis que Ag désigne l'argent."
        ),
        QuizQuestion(
            id = 28,
            category = QuizCategory.SCIENCE,
            difficulty = Difficulty.EASY,
            question = "Combien d'os compte environ le squelette d'un être humain adulte ?",
            options = listOf("206 os", "154 os", "312 os", "98 os"),
            correctIndex = 0,
            explanation = "Un adulte possède 206 os, alors qu'un nouveau-né en compte environ 270 qui fusionnent progressivement durant la croissance."
        ),
        QuizQuestion(
            id = 29,
            category = QuizCategory.SCIENCE,
            difficulty = Difficulty.MEDIUM,
            question = "Quelle est approximativement la vitesse de la lumière dans le vide ?",
            options = listOf("300 000 km/s", "150 000 km/s", "30 000 km/s", "1 080 000 km/s"),
            correctIndex = 0,
            explanation = "La lumière voyage dans le vide à exactement 299 792 458 mètres par seconde, soit près de 300 000 km/s."
        ),
        QuizQuestion(
            id = 30,
            category = QuizCategory.SCIENCE,
            difficulty = Difficulty.MEDIUM,
            question = "Quel organite cellulaire est considéré comme la « centrale énergétique » des cellules eucaryotes ?",
            options = listOf("La mitochondrie", "Le ribosome", "L'appareil de Golgi", "Le lysosome"),
            correctIndex = 0,
            explanation = "La mitochondrie produit l'ATP, la molécule énergétique utilisée par la cellule pour assurer ses fonctions vitales."
        ),
        QuizQuestion(
            id = 31,
            category = QuizCategory.SCIENCE,
            difficulty = Difficulty.MEDIUM,
            question = "Quelle unité mesure la fréquence d'un phénomène périodique comme une onde sonore ?",
            options = listOf("Le hertz", "Le joule", "Le watt", "Le pascal"),
            correctIndex = 0,
            explanation = "Nommé en hommage au physicien Heinrich Hertz, 1 hertz (Hz) correspond à une oscillation complète par seconde."
        ),
        QuizQuestion(
            id = 32,
            category = QuizCategory.SCIENCE,
            difficulty = Difficulty.MEDIUM,
            question = "Quel scientifique a formulé la théorie de la relativité générale en 1915 ?",
            options = listOf("Albert Einstein", "Isaac Newton", "Niels Bohr", "Max Planck"),
            correctIndex = 0,
            explanation = "Albert Einstein y décrit la gravitation non plus comme une force à distance, mais comme une courbure de l'espace-temps."
        ),
        QuizQuestion(
            id = 33,
            category = QuizCategory.SCIENCE,
            difficulty = Difficulty.HARD,
            question = "Quelle particule subatomique de charge nulle compose le noyau avec les protons ?",
            options = listOf("Le neutron", "L'électron", "Le positron", "Le muon"),
            correctIndex = 0,
            explanation = "Découvert par James Chadwick en 1932, le neutron stabilise le noyau atomique en compensant la répulsion électrique entre protons."
        ),
        QuizQuestion(
            id = 34,
            category = QuizCategory.SCIENCE,
            difficulty = Difficulty.HARD,
            question = "Quel métal est liquide à température ambiante (environ 20 °C) ?",
            options = listOf("Le mercure", "Le lithium", "Le gallium", "Le sodium"),
            correctIndex = 0,
            explanation = "Le mercure (Hg) fond à −38,8 °C, ce qui en fait le seul métal pur liquide à température ambiante."
        ),
        QuizQuestion(
            id = 35,
            category = QuizCategory.SCIENCE,
            difficulty = Difficulty.HARD,
            question = "Quelle chercheuse a obtenu le prix Nobel de chimie en 2020 avec Jennifer Doudna pour CRISPR-Cas9 ?",
            options = listOf("Emmanuelle Charpentier", "Françoise Barré-Sinoussi", "Katalin Karikó", "Donna Strickland"),
            correctIndex = 0,
            explanation = "La microbiologiste française Emmanuelle Charpentier et l'Américaine Jennifer Doudna ont mis au point les « ciseaux génétiques » CRISPR-Cas9."
        ),
        QuizQuestion(
            id = 36,
            category = QuizCategory.SCIENCE,
            difficulty = Difficulty.HARD,
            question = "Quel est le nom du satellite naturel le plus grand de Saturne ?",
            options = listOf("Titan", "Ganymède", "Europe", "Triton"),
            correctIndex = 0,
            explanation = "Titan possède une atmosphère dense riche en azote et des lacs d'hydrocarbures liquides à sa surface."
        ),

        // ===================== ARTS & LITTÉRATURE (12 questions) =====================
        QuizQuestion(
            id = 37,
            category = QuizCategory.ARTS,
            difficulty = Difficulty.EASY,
            question = "Qui a peint le célèbre tableau « La Joconde » conservé au musée du Louvre ?",
            options = listOf("Léonard de Vinci", "Michel-Ange", "Raphaël", "Sandro Botticelli"),
            correctIndex = 0,
            explanation = "Réalisé entre 1503 et 1519 par Léonard de Vinci, le portrait de Mona Lisa est l'une des œuvres les plus célèbres au monde."
        ),
        QuizQuestion(
            id = 38,
            category = QuizCategory.ARTS,
            difficulty = Difficulty.EASY,
            question = "Quel écrivain français est l'auteur des romans « Les Misérables » et « Notre-Dame de Paris » ?",
            options = listOf("Victor Hugo", "Émile Zola", "Alexandre Dumas", "Honoré de Balzac"),
            correctIndex = 0,
            explanation = "Figure majeure du romantisme français, Victor Hugo publia « Notre-Dame de Paris » en 1831 et « Les Misérables » en 1862."
        ),
        QuizQuestion(
            id = 39,
            category = QuizCategory.ARTS,
            difficulty = Difficulty.EASY,
            question = "Quel instrument de musique possède généralement 88 touches blanches et noires ?",
            options = listOf("Le piano", "Le clavecin", "L'accordéon", "L'orgue de Barbarie"),
            correctIndex = 0,
            explanation = "Le piano moderne standard dispose de 88 touches : 52 touches blanches et 36 touches noires couvrant plus de sept octaves."
        ),
        QuizQuestion(
            id = 40,
            category = QuizCategory.ARTS,
            difficulty = Difficulty.EASY,
            question = "Qui a écrit le conte philosophique « Le Petit Prince » ?",
            options = listOf("Antoine de Saint-Exupéry", "Jules Verne", "Albert Camus", "Marcel Pagnol"),
            correctIndex = 0,
            explanation = "Publié en 1943 à New York avec les aquarelles de l'auteur, « Le Petit Prince » est l'un des livres les plus traduits au monde."
        ),
        QuizQuestion(
            id = 41,
            category = QuizCategory.ARTS,
            difficulty = Difficulty.MEDIUM,
            question = "Quel peintre néerlandais est l'auteur de « La Nuit étoilée » ?",
            options = listOf("Vincent van Gogh", "Johannes Vermeer", "Rembrandt", "Piet Mondrian"),
            correctIndex = 0,
            explanation = "Peinte en 1889 à Saint-Rémy-de-Provence, « La Nuit étoilée » illustre les coups de pinceau tourbillonnants caractéristiques de Van Gogh."
        ),
        QuizQuestion(
            id = 42,
            category = QuizCategory.ARTS,
            difficulty = Difficulty.MEDIUM,
            question = "De quel courant artistique Claude Monet est-il l'un des fondateurs majeurs ?",
            options = listOf("L'impressionnisme", "Le surréalisme", "Le cubisme", "Le fauvisme"),
            correctIndex = 0,
            explanation = "Le tableau « Impression, soleil levant » (1872) de Claude Monet a donné son nom au mouvement impressionniste."
        ),
        QuizQuestion(
            id = 43,
            category = QuizCategory.ARTS,
            difficulty = Difficulty.MEDIUM,
            question = "Dans la tragédie de Shakespeare, quel prince danois prononce « Être ou ne pas être » ?",
            options = listOf("Hamlet", "Macbeth", "Othello", "Roméo"),
            correctIndex = 0,
            explanation = "Ce célèbre monologue apparaît à l'acte III de « Hamlet », pièce écrite par William Shakespeare vers 1600."
        ),
        QuizQuestion(
            id = 44,
            category = QuizCategory.ARTS,
            difficulty = Difficulty.MEDIUM,
            question = "Quel compositeur autrichien prodige a écrit « La Flûte enchantée » ?",
            options = listOf("Wolfgang Amadeus Mozart", "Ludwig van Beethoven", "Franz Schubert", "Joseph Haydn"),
            correctIndex = 0,
            explanation = "Créée à Vienne en 1791, peu avant la mort de Mozart, « La Flûte enchantée » est l'un des opéras les plus joués du répertoire."
        ),
        QuizQuestion(
            id = 45,
            category = QuizCategory.ARTS,
            difficulty = Difficulty.HARD,
            question = "Quel architecte catalan a conçu la basilique de la Sagrada Família à Barcelone ?",
            options = listOf("Antoni Gaudí", "Le Corbusier", "Frank Lloyd Wright", "Oscar Niemeyer"),
            correctIndex = 0,
            explanation = "Antoni Gaudí consacra plus de quarante ans de sa vie à ce chef-d'œuvre du modernisme catalan commencé en 1882."
        ),
        QuizQuestion(
            id = 46,
            category = QuizCategory.ARTS,
            difficulty = Difficulty.HARD,
            question = "Quel roman d'Albert Camus débute par la phrase « Aujourd'hui, maman est morte » ?",
            options = listOf("L'Étranger", "La Peste", "La Chute", "Le Mythe de Sisyphe"),
            correctIndex = 0,
            explanation = "Publié en 1942, « L'Étranger » suit Meursault à Alger et constitue une œuvre clé de la philosophie de l'absurde."
        ),
        QuizQuestion(
            id = 47,
            category = QuizCategory.ARTS,
            difficulty = Difficulty.HARD,
            question = "Quel sculpteur français a réalisé « Le Penseur » et « Les Bourgeois de Calais » ?",
            options = listOf("Auguste Rodin", "Camille Claudel", "Constantin Brâncuși", "Alberto Giacometti"),
            correctIndex = 0,
            explanation = "Auguste Rodin est considéré comme le père de la sculpture moderne pour son expressivité et le travail de la matière."
        ),
        QuizQuestion(
            id = 48,
            category = QuizCategory.ARTS,
            difficulty = Difficulty.HARD,
            question = "Quel écrivain colombien, prix Nobel de littérature 1982, a écrit « Cent ans de solitude » ?",
            options = listOf("Gabriel García Márquez", "Mario Vargas Llosa", "Jorge Luis Borges", "Pablo Neruda"),
            correctIndex = 0,
            explanation = "Publié en 1967, « Cent ans de solitude » raconte l'histoire de la famille Buendía à Macondo et incarne le réalisme magique."
        ),

        // ===================== SPORT (12 questions) =====================
        QuizQuestion(
            id = 49,
            category = QuizCategory.SPORT,
            difficulty = Difficulty.EASY,
            question = "Combien de joueurs composent une équipe de football sur le terrain lors du coup d'envoi ?",
            options = listOf("11 joueurs", "9 joueurs", "10 joueurs", "12 joueurs"),
            correctIndex = 0,
            explanation = "Une équipe de football aligne 11 joueurs sur le terrain, dont 10 joueurs de champ et 1 gardien de but."
        ),
        QuizQuestion(
            id = 50,
            category = QuizCategory.SPORT,
            difficulty = Difficulty.EASY,
            question = "Quelle ville a accueilli les Jeux olympiques d'été en 2024 ?",
            options = listOf("Paris", "Tokyo", "Los Angeles", "Londres"),
            correctIndex = 0,
            explanation = "Paris a organisé les Jeux olympiques d'été du 26 juillet au 11 août 2024, exactement cent ans après les JO de 1924."
        ),
        QuizQuestion(
            id = 51,
            category = QuizCategory.SPORT,
            difficulty = Difficulty.EASY,
            question = "Dans quel sport utilise-t-on une raquette et un volant ?",
            options = listOf("Le badminton", "Le tennis de table", "Le squash", "Le padel"),
            correctIndex = 0,
            explanation = "Le badminton se joue avec des raquettes légères et un volant traditionnellement composé de plumes d'oie ou de plastique."
        ),
        QuizQuestion(
            id = 52,
            category = QuizCategory.SPORT,
            difficulty = Difficulty.EASY,
            question = "Quelle est la distance officielle d'un marathon ?",
            options = listOf("42,195 km", "40,000 km", "21,097 km", "50,000 km"),
            correctIndex = 0,
            explanation = "La distance de 42,195 km a été fixée lors des JO de Londres en 1908 entre le château de Windsor et le stade olympique."
        ),
        QuizQuestion(
            id = 53,
            category = QuizCategory.SPORT,
            difficulty = Difficulty.MEDIUM,
            question = "Quel pays détient le record du plus grand nombre de victoires en Coupe du monde masculine de football ?",
            options = listOf("Le Brésil", "L'Allemagne", "L'Italie", "L'Argentine"),
            correctIndex = 0,
            explanation = "Le Brésil a remporté cinq Coupes du monde (1958, 1962, 1970, 1994 et 2002), un record absolu."
        ),
        QuizQuestion(
            id = 54,
            category = QuizCategory.SPORT,
            difficulty = Difficulty.MEDIUM,
            question = "Quel tournoi de tennis du Grand Chelem se dispute sur terre battue ?",
            options = listOf("Roland-Garros", "Wimbledon", "L'US Open", "L'Open d'Australie"),
            correctIndex = 0,
            explanation = "Disputé à Paris depuis la fin du XIXe siècle, Roland-Garros est le seul tournoi du Grand Chelem joué sur terre battue."
        ),
        QuizQuestion(
            id = 55,
            category = QuizCategory.SPORT,
            difficulty = Difficulty.MEDIUM,
            question = "Quel athlète jamaïcain détient le record du monde du 100 mètres en 9 s 58 ?",
            options = listOf("Usain Bolt", "Yohan Blake", "Carl Lewis", "Asafa Powell"),
            correctIndex = 0,
            explanation = "Usain Bolt a établi ce record historique lors des championnats du monde d'athlétisme à Berlin en août 2009."
        ),
        QuizQuestion(
            id = 56,
            category = QuizCategory.SPORT,
            difficulty = Difficulty.MEDIUM,
            question = "Combien de points vaut un essai transformé au rugby à XV ?",
            options = listOf("7 points", "5 points", "6 points", "8 points"),
            correctIndex = 0,
            explanation = "Au rugby à XV, un essai rapporte 5 points et sa transformation réussie ajoute 2 points supplémentaires, soit 7 points."
        ),
        QuizQuestion(
            id = 57,
            category = QuizCategory.SPORT,
            difficulty = Difficulty.HARD,
            question = "Quel nageur américain est l'athlète le plus médaillé de l'histoire des Jeux olympiques avec 28 médailles ?",
            options = listOf("Michael Phelps", "Mark Spitz", "Caeleb Dressel", "Ian Thorpe"),
            correctIndex = 0,
            explanation = "Michael Phelps a remporté 28 médailles olympiques entre 2004 et 2016, dont 23 en or."
        ),
        QuizQuestion(
            id = 58,
            category = QuizCategory.SPORT,
            difficulty = Difficulty.HARD,
            question = "Quel pays a remporté la première édition de la Coupe d'Afrique des Nations (CAN) en 1957 ?",
            options = listOf("L'Égypte", "Le Ghana", "L'Éthiopie", "Le Soudan"),
            correctIndex = 0,
            explanation = "Organisée au Soudan en 1957 avec trois équipes participantes, la première CAN a été remportée par l'Égypte."
        ),
        QuizQuestion(
            id = 59,
            category = QuizCategory.SPORT,
            difficulty = Difficulty.HARD,
            question = "Dans quelle discipline la gymnaste Simone Biles a-t-elle remporté de multiples titres olympiques et mondiaux ?",
            options = listOf("La gymnastique artistique", "La gymnastique rythmique", "Le patinage artistique", "Le plongeon"),
            correctIndex = 0,
            explanation = "Simone Biles est l'une des gymnastes artistiques les plus titrées de l'histoire avec plus de 30 médailles mondiales et olympiques."
        ),
        QuizQuestion(
            id = 60,
            category = QuizCategory.SPORT,
            difficulty = Difficulty.HARD,
            question = "Quel footballeur africain reste à ce jour l'unique joueur du continent lauréat du Ballon d'Or ?",
            options = listOf("George Weah", "Didier Drogba", "Samuel Eto'o", "Sadio Mané"),
            correctIndex = 0,
            explanation = "L'attaquant libérien George Weah a remporté le Ballon d'Or en 1995 sous les couleurs du PSG puis de l'AC Milan."
        ),

        // ===================== CULTURE AFRICAINE & MONDIALE (12 questions) =====================
        QuizQuestion(
            id = 61,
            category = QuizCategory.AFRICA_WORLD,
            difficulty = Difficulty.EASY,
            question = "Quel célèbre fleuve traverse l'Égypte du sud au nord pour se jeter dans la mer Méditerranée ?",
            options = listOf("Le Nil", "Le Congo", "Le Niger", "Le Zambèze"),
            correctIndex = 0,
            explanation = "Long d'environ 6 650 km, le Nil a nourri la civilisation de l'Égypte antique grâce à ses crues annuelles fertiles."
        ),
        QuizQuestion(
            id = 62,
            category = QuizCategory.AFRICA_WORLD,
            difficulty = Difficulty.EASY,
            question = "Quelle est la plus haute montagne du continent africain ?",
            options = listOf("Le Kilimandjaro", "Le mont Kenya", "Le mont Atlas", "Le mont Cameroun"),
            correctIndex = 0,
            explanation = "Situé en Tanzanie, le massif du Kilimandjaro culmine à 5 895 mètres au pic Uhuru."
        ),
        QuizQuestion(
            id = 63,
            category = QuizCategory.AFRICA_WORLD,
            difficulty = Difficulty.EASY,
            question = "Quelle fête japonaise célèbre au printemps l'observation des cerisiers en fleurs ?",
            options = listOf("Hanami", "Diwali", "Songkran", "Nowruz"),
            correctIndex = 0,
            explanation = "« Hanami » signifie littéralement « regarder les fleurs » et rassemble familles et amis sous les sakura en fleurs."
        ),
        QuizQuestion(
            id = 64,
            category = QuizCategory.AFRICA_WORLD,
            difficulty = Difficulty.EASY,
            question = "Quel instrument de percussion ouest-africain en forme de calice se joue à mains nues ?",
            options = listOf("Le djembé", "La kora", "Le balafon", "Le sitar"),
            correctIndex = 0,
            explanation = "Originaire de l'Empire du Mali, le djembé est taillé dans un tronc d'arbre et recouvert d'une peau de chèvre tendue."
        ),
        QuizQuestion(
            id = 65,
            category = QuizCategory.AFRICA_WORLD,
            difficulty = Difficulty.MEDIUM,
            question = "Quelle cité malienne abrite de célèbres manuscrits anciens et la mosquée de Djingareyber ?",
            options = listOf("Tombouctou", "Djenné", "Gao", "Ségou"),
            correctIndex = 0,
            explanation = "Carrefour intellectuel et commercial dès le XIVe siècle, Tombouctou conserve des centaines de milliers de manuscrits anciens."
        ),
        QuizQuestion(
            id = 66,
            category = QuizCategory.AFRICA_WORLD,
            difficulty = Difficulty.MEDIUM,
            question = "Quel souverain de l'Empire du Mali au XIVe siècle est célèbre pour son fastueux pèlerinage à La Mecque en 1324 ?",
            options = listOf("Mansa Moussa", "Soundiata Keïta", "Askia Mohammed", "Samory Touré"),
            correctIndex = 0,
            explanation = "Mansa Moussa (Kankou Moussa) fit rayonner l'Empire du Mali sur les cartes médiévales européennes et arabes."
        ),
        QuizQuestion(
            id = 67,
            category = QuizCategory.AFRICA_WORLD,
            difficulty = Difficulty.MEDIUM,
            question = "Dans quelle ville du Sénégal se trouve l'île de Gorée, lieu de mémoire classé à l'UNESCO ?",
            options = listOf("Dakar", "Saint-Louis", "Ziguinchor", "Thiès"),
            correctIndex = 0,
            explanation = "Située face à la rade de Dakar, l'île de Gorée témoigne de l'histoire de la traite atlantique et abrite la Maison des Esclaves."
        ),
        QuizQuestion(
            id = 68,
            category = QuizCategory.AFRICA_WORLD,
            difficulty = Difficulty.MEDIUM,
            question = "Quelle langue africaine, parlée de la Tanzanie au Kenya et en RDC, sert de langue véhiculaire en Afrique de l'Est ?",
            options = listOf("Le swahili", "Le haoussa", "Le zoulou", "L'amharique"),
            correctIndex = 0,
            explanation = "Le kiswahili est parlé par plus de 150 millions de locuteurs en Afrique de l'Est et centrale et est langue officielle de l'Union africaine."
        ),
        QuizQuestion(
            id = 69,
            category = QuizCategory.AFRICA_WORLD,
            difficulty = Difficulty.HARD,
            question = "En quelle année la Côte d'Ivoire, le Sénégal et plusieurs autres pays d'Afrique francophone ont-ils accédé à l'indépendance ?",
            options = listOf("1960", "1956", "1964", "1958"),
            correctIndex = 0,
            explanation = "L'année 1960 est appelée « l'année de l'Afrique » car dix-sept États africains y proclamèrent leur indépendance."
        ),
        QuizQuestion(
            id = 70,
            category = QuizCategory.AFRICA_WORLD,
            difficulty = Difficulty.HARD,
            question = "Quelle reine guerrière de l'ancien royaume de Ndongo et Matamba (actuel Angola) résista aux Portugais au XVIIe siècle ?",
            options = listOf("Nzinga Mbande", "Yaa Asantewaa", "Amina de Zaria", "Ranavalona Ière"),
            correctIndex = 0,
            explanation = "La reine Nzinga mena pendant plus de trente ans une résistance diplomatique et militaire remarquée contre la colonisation portugaise."
        ),
        QuizQuestion(
            id = 71,
            category = QuizCategory.AFRICA_WORLD,
            difficulty = Difficulty.HARD,
            question = "Quel écrivain nigérian fut en 1986 le premier auteur d'Afrique subsaharienne à recevoir le prix Nobel de littérature ?",
            options = listOf("Wole Soyinka", "Chinua Achebe", "Léopold Sédar Senghor", "Ngũgĩ wa Thiong'o"),
            correctIndex = 0,
            explanation = "Dramaturge, poète et essayiste yoruba, Wole Soyinka a reçu le prix Nobel de littérature en 1986 pour l'ensemble de son œuvre."
        ),
        QuizQuestion(
            id = 72,
            category = QuizCategory.AFRICA_WORLD,
            difficulty = Difficulty.HARD,
            question = "Quel site archéologique d'Éthiopie abrite onze églises monolithiques creusées directement dans la roche volcanique ?",
            options = listOf("Lalibela", "Aksoum", "Gondar", "Harar"),
            correctIndex = 0,
            explanation = "Creusées au XIIe et XIIIe siècles sous le règne du roi Gebre Mesqel Lalibela, ces églises sont classées au patrimoine mondial de l'UNESCO."
        )
    )

    fun selectQuestions(
        category: QuizCategory,
        difficulty: Difficulty,
        count: Int = QUESTIONS_PER_GAME,
        random: Random = Random.Default
    ): List<QuizQuestion> {
        val pool = if (category == QuizCategory.ALL) {
            allQuestions
        } else {
            allQuestions.filter { it.category == category }
        }

        val exactMatches = pool.filter { it.difficulty == difficulty }.shuffled(random)
        if (exactMatches.size >= count) {
            return exactMatches.take(count).map { it.withShuffledOptions(random) }
        }

        val remainingNeeded = count - exactMatches.size
        val secondaryMatches = pool
            .filter { it.difficulty != difficulty }
            .sortedBy { other ->
                kotlin.math.abs(other.difficulty.ordinal - difficulty.ordinal)
            }
            .groupBy { kotlin.math.abs(it.difficulty.ordinal - difficulty.ordinal) }
            .toSortedMap()
            .values
            .flatMap { it.shuffled(random) }
            .take(remainingNeeded)

        return (exactMatches + secondaryMatches)
            .shuffled(random)
            .take(count)
            .map { it.withShuffledOptions(random) }
    }
}
