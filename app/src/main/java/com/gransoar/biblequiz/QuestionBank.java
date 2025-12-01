package com.gransoar.biblequiz;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class QuestionBank {
	private static final Random random = new Random();
	
	public static List<Question> getQuestions(String category, int count) {
		return getQuestions(category, count, null);
	}
	
	public static List<Question> getQuestions(String category, int count, String difficulty) {
		List<Question> allQuestions;
		
		// Check for mixed mode
		if (category.equalsIgnoreCase("mixed") || category.equalsIgnoreCase("all")) {
			allQuestions = getAllQuestionsFromAllCategories();
		} else {
			allQuestions = getAllQuestionsForCategory(category);
		}
		
		if (allQuestions.isEmpty()) {
			return getDefaultQuestions(count);
		}
		
		// Filter by difficulty if specified
		if (difficulty != null && !difficulty.isEmpty()) {
			List<Question> filtered = new ArrayList<>();
			for (Question q : allQuestions) {
				if (q.getDifficulty().equalsIgnoreCase(difficulty)) {
					filtered.add(q);
				}
			}
			allQuestions = filtered.isEmpty() ? allQuestions : filtered;
		}
		
		// Shuffle and return requested count
		List<Question> shuffled = new ArrayList<>(allQuestions);
		java.util.Collections.shuffle(shuffled);
		
		int returnCount = Math.min(count, shuffled.size());
		return shuffled.subList(0, returnCount);
	}
	
	private static List<Question> getAllQuestionsFromAllCategories() {
		List<Question> allQuestions = new ArrayList<>();
		allQuestions.addAll(getGenesisQuestions());
		allQuestions.addAll(getExodusQuestions());
		allQuestions.addAll(getPsalmsQuestions());
		allQuestions.addAll(getProverbsQuestions());
		allQuestions.addAll(getKingsQuestions());
		allQuestions.addAll(getMatthewQuestions());
		allQuestions.addAll(getJohnQuestions());
		allQuestions.addAll(getActsQuestions());
		allQuestions.addAll(getRomansQuestions());
		allQuestions.addAll(getCorinthiansQuestions());
		allQuestions.addAll(getRevelationQuestions());
		allQuestions.addAll(getProphecyQuestions());
		return allQuestions;
	}

private static List<Question> getAllQuestionsForCategory(String category) {
	android.util.Log.d("QuestionBank", "Getting questions for category: '" + category + "'");
	
	List<Question> questions = new ArrayList<>();
	
	switch (category.toLowerCase()) {
		case "genesis":
			android.util.Log.d("QuestionBank", "Loading Genesis questions");
			return getGenesisQuestions();
		case "exodus":
			android.util.Log.d("QuestionBank", "Loading Exodus questions");
			return getExodusQuestions();
		case "psalms":
			android.util.Log.d("QuestionBank", "Loading Psalms questions");
			return getPsalmsQuestions();
		case "proverbs":
			android.util.Log.d("QuestionBank", "Loading Proverbs questions");
			return getProverbsQuestions();
		case "kings":
			android.util.Log.d("QuestionBank", "Loading 1 Kings questions");
			return getKingsQuestions();
		case "matthew":
			android.util.Log.d("QuestionBank", "Loading Matthew questions");
			return getMatthewQuestions();
		case "john":
			android.util.Log.d("QuestionBank", "Loading John questions");
			return getJohnQuestions();
		case "acts":
			android.util.Log.d("QuestionBank", "Loading Acts questions");
			return getActsQuestions();
		case "romans":
			android.util.Log.d("QuestionBank", "Loading Romans questions");
			return getRomansQuestions();
		case "corinthians":
			android.util.Log.d("QuestionBank", "Loading 1 Corinthians questions");
			return getCorinthiansQuestions();
		case "revelation":
			android.util.Log.d("QuestionBank", "Loading Revelation questions");
			return getRevelationQuestions();
		case "prophecy":
			android.util.Log.d("QuestionBank", "Loading Prophecy questions");
			return getProphecyQuestions();
		case "general":
			android.util.Log.d("QuestionBank", "Loading General questions");
			return getDefaultQuestions(10);
		default:
			android.util.Log.w("QuestionBank", "Unknown category '" + category + "', using default questions");
			return getDefaultQuestions(10);
	}
}

private static List<Question> getGenesisQuestions() {
		List<Question> questions = new ArrayList<>();
		questions.add(new Question(
			"What did God create on the first day?",     // question
			"Light",                                     // optionA
			"Water",                                     // optionB
			"Land",                                      // optionC
			"Animals",                                   // optionD
			"A",                                         // correctAnswer
			"Genesis",                                   // category
			"Easy",                                      // difficulty
			"Genesis 1:3 - 'And God said, Let there be light: and there was light.'" // explanation
		));
		questions.add(new Question(
			"Who were the first man and woman?",
			"Abraham and Sarah",
			"Adam and Eve",
			"Isaac and Rebecca",
			"Jacob and Rachel",
			"B",
			"Genesis", "Easy", "Genesis 2:7, 2:22 - God formed man from dust and woman from his rib."
		));
		questions.add(new Question(
			"What was the forbidden fruit from?",
			"Tree of Life",
			"Tree of Knowledge of Good and Evil",
			"Apple Tree",
			"Fig Tree",
			"B",
			"Genesis", "Medium", "Genesis 2:17 - 'But of the tree of the knowledge of good and evil thou shalt not eat.'"
		));
		questions.add(new Question(
			"Who built the ark?",
			"Moses",
			"Abraham", 
			"Noah",
			"David",
			"C",
			"Genesis", "Easy", "Genesis 6:14 - 'Make thee an ark of gopher wood.'"
		));
		questions.add(new Question(
			"How many of each clean animal did Noah take?",
			"Two",
			"Seven pairs",
			"One",
			"Ten",
			"B",
			"Genesis", "Hard", "Genesis 7:2 - 'Of every clean beast thou shalt take to thee by sevens.'"
		));
		questions.add(new Question(
			"What sign did God give Noah after the flood?",
			"Lightning", "Rainbow", "Dove", "Star",
			"B",
			"Genesis", "Easy", "Genesis 9:13 - 'I do set my bow in the cloud.'"
		));
		questions.add(new Question(
			"Who was Abraham's first son?",
			"Isaac", "Ishmael", "Jacob", "Joseph",
			"B",
			"Genesis", "Medium", "Genesis 16:15 - 'And Hagar bare Abram a son: and Abram called his son's name, which Hagar bare, Ishmael.'"
		));
		questions.add(new Question(
			"What did Abraham almost sacrifice?",
			"A lamb", "His son Isaac", "A bull", "Gold",
			"B",  // FIXED: Was "His son Isaac", now "B"
			"Genesis", "Medium", "Genesis 22:2 - 'Take now thy son, thine only son Isaac, whom thou lovest.'"
		));
		questions.add(new Question(
			"Who sold his birthright for a meal?",
			"Jacob", "Isaac", "Esau", "Joseph",
			"C",  // FIXED: Was "Esau", now "C"
			"Genesis", "Medium", "Genesis 25:33 - 'And he sold his birthright unto Jacob.'"
		));
		questions.add(new Question(
			"How many sons did Jacob have?",
			"Ten", "Eleven", "Twelve", "Thirteen",
			"C",  // FIXED: Was "Twelve", now "C"
			"Genesis", "Easy", "Genesis 35:22 - 'Now the sons of Jacob were twelve.'"
		));
		questions.add(new Question(
			"Where did Joseph's brothers sell him?",
			"Egypt", "Canaan", "Babylon", "Rome",
			"A",
			"Genesis", "Medium", "Genesis 37:28 - 'Then there passed by Midianites merchantmen; and they drew and lifted up Joseph out of the pit, and sold Joseph to the Ishmeelites for twenty pieces of silver: and they brought Joseph into Egypt.'"
		));
		questions.add(new Question(
			"What did Joseph interpret in prison?",
			"Visions", "Dreams", "Prophecies", "Stars",
			"B",
			"Genesis", "Easy", "Genesis 40:8 - 'And they said unto him, We have dreamed a dream, and there is no interpreter of it.'"
		));
		questions.add(new Question(
			"How old was Abraham when Isaac was born?",
			"75 years", "90 years", "100 years", "120 years",
			"C",
			"Genesis", "Hard", "Genesis 21:5 - 'And Abraham was an hundred years old, when his son Isaac was born unto him.'"
		));
		questions.add(new Question(
			"What city did Lot escape to?",
			"Sodom", "Gomorrah", "Zoar", "Hebron",
			"C",
			"Genesis", "Hard", "Genesis 19:22 - 'Haste thee, escape thither; for I cannot do any thing till thou be come thither. Therefore the name of the city was called Zoar.'"
		));
		questions.add(new Question(
			"Who wrestled with an angel?",
			"Abraham", "Isaac", "Jacob", "Joseph",
			"C",
			"Genesis", "Medium", "Genesis 32:24 - 'And Jacob was left alone; and there wrestled a man with him until the breaking of the day.'"
		));
		questions.add(new Question(
			"What was Jacob's new name?",
			"Israel", "Judah", "Benjamin", "Abraham",
			"A",
			"Genesis", "Easy", "Genesis 32:28 - 'Thy name shall be called no more Jacob, but Israel.'"
		));
		questions.add(new Question(
			"Who was Jacob's favorite son?",
			"Reuben", "Judah", "Joseph", "Benjamin",
			"C",
			"Genesis", "Easy", "Genesis 37:3 - 'Now Israel loved Joseph more than all his children.'"
		));
		questions.add(new Question(
			"What did Joseph's brothers dip his coat in?",
			"Water", "Oil", "Blood", "Wine",
			"C",
			"Genesis", "Medium", "Genesis 37:31 - 'And they took Joseph's coat, and killed a kid of the goats, and dipped the coat in the blood.'"
		));
		questions.add(new Question(
			"Who was Joseph's master in Egypt?",
			"Pharaoh", "Potiphar", "Potiphera", "Zaphnath-paaneah",
			"B",
			"Genesis", "Medium", "Genesis 39:1 - 'And Potiphar, an officer of Pharaoh, captain of the guard, an Egyptian, bought him.'"
		));
		questions.add(new Question(
			"How many years of famine did Joseph predict?",
			"Three", "Five", "Seven", "Ten",
			"C",
			"Genesis", "Medium", "Genesis 41:27 - 'And the seven thin and ill favoured kine that came up after them are seven years; and the seven empty ears blasted with the east wind shall be seven years of famine.'"
		));
		questions.add(new Question(
			"Who was Joseph's Egyptian wife?",
			"Asenath", "Hagar", "Keturah", "Bilhah",
			"A",
			"Genesis", "Hard", "Genesis 41:45 - 'And Pharaoh called Joseph's name Zaphnathpaaneah; and he gave him to wife Asenath the daughter of Potipherah priest of On.'"
		));
		questions.add(new Question(
			"How many days did it rain during the flood?",
			"20 days and nights", "30 days and nights", "40 days and nights", "50 days and nights",
			"C",
			"Genesis", "Easy", "Genesis 7:12 - 'And the rain was upon the earth forty days and forty nights.'"
		));
		questions.add(new Question(
			"What bird did Noah send out first?",
			"Dove", "Raven", "Eagle", "Sparrow",
			"B",
			"Genesis", "Medium", "Genesis 8:7 - 'And he sent forth a raven, which went forth to and fro, until the waters were dried up from off the earth.'"
		));
		questions.add(new Question(
			"What did the dove bring back?",
			"Flower", "Olive leaf", "Cedar branch", "Fig",
			"B",
			"Genesis", "Easy", "Genesis 8:11 - 'And the dove came in to him in the evening; and, lo, in her mouth was an olive leaf pluckt off.'"
		));
		questions.add(new Question(
			"What was Abram's original name?",
			"Abraham", "Abram", "Ibrahim", "Aaron",
			"B",
			"Genesis", "Easy", "Genesis 17:5 - 'Neither shall thy name any more be called Abram, but thy name shall be Abraham.'"
		));
		questions.add(new Question(
			"Where was Abraham originally from?",
			"Egypt", "Canaan", "Ur of the Chaldees", "Babylon",
			"C",
			"Genesis", "Medium", "Genesis 11:31 - 'And Terah took Abram his son, and Lot the son of Haran his son's son, and Sarai his daughter in law, his son Abram's wife; and they went forth with them from Ur of the Chaldees.'"
		));
		questions.add(new Question(
			"Who was Rebekah's father?",
			"Laban", "Bethuel", "Nahor", "Terah",
			"B",
			"Genesis", "Hard", "Genesis 24:24 - 'And she said unto him, I am the daughter of Bethuel the son of Milcah, which she bare unto Nahor.'"
		));
		questions.add(new Question(
			"Which son did Isaac favor?",
			"Jacob", "Esau", "Joseph", "Benjamin",
			"B",
			"Genesis", "Medium", "Genesis 25:28 - 'And Isaac loved Esau, because he did eat of his venison: but Rebekah loved Jacob.'"
		));
		questions.add(new Question(
			"What did Jacob use for a pillow?",
			"Clothes", "Hay", "A stone", "Wood",
			"C",
			"Genesis", "Medium", "Genesis 28:11 - 'And he took of the stones of that place, and put them for his pillows, and lay down in that place to sleep.'"
		));
		questions.add(new Question(
			"How many years did Jacob work for Rachel?",
			"Seven", "Fourteen", "Twenty", "Twenty-one",
			"B",
			"Genesis", "Medium", "Genesis 29:18-30 - Jacob worked seven years for Rachel, but was given Leah. He then worked another seven years for Rachel.'"
		));
		questions.add(new Question(
			"Who was Leah's firstborn son?",
			"Simeon", "Reuben", "Levi", "Judah",
			"B",
			"Genesis", "Hard", "Genesis 29:32 - 'And Leah conceived, and bare a son, and she called his name Reuben.'"
		));
		questions.add(new Question(
			"What did God change Sarai's name to?",
			"Sara", "Sarah", "Hannah", "Rachel",
			"B",
			"Genesis", "Easy", "Genesis 17:15 - 'As for Sarai thy wife, thou shalt not call her name Sarai, but Sarah shall her name be.'"
		));
		questions.add(new Question(
			"How old was Sarah when she died?",
			"90 years", "110 years", "127 years", "150 years",
			"C",
			"Genesis", "Hard", "Genesis 23:1 - 'And Sarah was an hundred and seven and twenty years old.'"
		));
		questions.add(new Question(
			"What language did God confuse at Babel?",
			"One language", "Two languages", "Many languages", "Hebrew only",
			"C",
			"Genesis", "Easy", "Genesis 11:7 - 'Go to, let us go down, and there confound their language, that they may not understand one another's speech.'"
		));
		questions.add(new Question(
			"Who was Enoch's son?",
			"Noah", "Methuselah", "Lamech", "Shem",
			"B",
			"Genesis", "Hard", "Genesis 5:21 - 'And Enoch lived sixty and five years, and begat Methuselah.'"
		));
		questions.add(new Question(
			"How old was Methuselah when he died?",
			"777 years", "850 years", "969 years", "1000 years",
			"C",
			"Genesis", "Hard", "Genesis 5:27 - 'And all the days of Methuselah were nine hundred sixty and nine years: and he died.'"
		));
		questions.add(new Question(
			"Who was the father of Canaan?",
			"Shem", "Ham", "Japheth", "Noah",
			"B",
			"Genesis", "Medium", "Genesis 9:18 - 'And the sons of Noah, that went forth of the ark, were Shem, and Ham, and Japheth: and Ham is the father of Canaan.'"
		));
		questions.add(new Question(
			"What was Isaac doing when Rebekah first saw him?",
			"Praying", "Meditating", "Hunting", "Working",
			"B",
			"Genesis", "Hard", "Genesis 24:63 - 'And Isaac went out to meditate in the field at the eventide.'"
		));
		questions.add(new Question(
			"Where did Abraham bury Sarah?",
			"Cave of Machpelah", "Cave of Adullam", "Garden of Eden", "Mount Sinai",
			"A",
			"Genesis", "Hard", "Genesis 23:19 - 'And after this, Abraham buried Sarah his wife in the cave of the field of Machpelah.'"
		));
		questions.add(new Question(
			"Who was Benjamin's mother?",
			"Leah", "Rachel", "Bilhah", "Zilpah",
			"B",
			"Genesis", "Medium", "Genesis 35:24 - 'The sons of Rachel; Joseph, and Benjamin.'"
		));
		questions.add(new Question(
			"What did Esau sell his birthright for?",
			"Gold", "Land", "Bread and lentil stew", "Livestock",
			"C",
			"Genesis", "Easy", "Genesis 25:34 - 'Then Jacob gave Esau bread and pottage of lentiles.'"
		));
		questions.add(new Question(
			"How many cubits long was the ark?",
			"200 cubits", "300 cubits", "400 cubits", "500 cubits",
			"B",
			"Genesis", "Hard", "Genesis 6:15 - 'And this is the fashion which thou shalt make it of: The length of the ark shall be three hundred cubits.'"
		));
		questions.add(new Question(
			"Who was the oldest man in the Bible?",
			"Noah", "Adam", "Methuselah", "Abraham",
			"C",
			"Genesis", "Medium", "Genesis 5:27 - Methuselah lived 969 years, the longest lifespan recorded.'"
		));
		questions.add(new Question(
			"What did Cain do for a living?",
			"Shepherd", "Farmer", "Hunter", "Fisherman",
			"B",
			"Genesis", "Easy", "Genesis 4:2 - 'And Abel was a keeper of sheep, but Cain was a tiller of the ground.'"
		));
		questions.add(new Question(
			"Where did Cain go after killing Abel?",
			"Egypt", "Land of Nod", "Canaan", "Babylon",
			"B",
			"Genesis", "Medium", "Genesis 4:16 - 'And Cain went out from the presence of the LORD, and dwelt in the land of Nod, on the east of Eden.'"
		));
		questions.add(new Question(
			"What sign did God put on Cain?",
			"A mark", "A scar", "A tattoo", "A brand",
			"A",
			"Genesis", "Easy", "Genesis 4:15 - 'And the LORD set a mark upon Cain, lest any finding him should kill him.'"
		));
		questions.add(new Question(
			"How many days was the earth flooded?",
			"40 days", "100 days", "150 days", "365 days",
			"C",
			"Genesis", "Hard", "Genesis 7:24 - 'And the waters prevailed upon the earth an hundred and fifty days.'"
		));
		questions.add(new Question(
			"What did God promise never to do again after the flood?",
			"Send rain", "Destroy the earth by water", "Create humans", "Send angels",
			"B",
			"Genesis", "Easy", "Genesis 9:11 - 'Neither shall all flesh be cut off any more by the waters of a flood.'"
		));
		questions.add(new Question(
			"Who was Lot's relationship to Abraham?",
			"Brother", "Nephew", "Cousin", "Son",
			"B",
			"Genesis", "Easy", "Genesis 12:5 - 'And Abram took Sarai his wife, and Lot his brother's son.'"
		));
		questions.add(new Question(
			"What happened to Lot's wife?",
			"She drowned", "She turned to salt", "She burned", "She disappeared",
			"B",
			"Genesis", "Easy", "Genesis 19:26 - 'But his wife looked back from behind him, and she became a pillar of salt.'"
		));
		questions.add(new Question(
			"Who was the father of the twelve tribes of Israel?",
			"Abraham", "Isaac", "Jacob", "Joseph",
			"C",
			"Genesis", "Easy", "Genesis 35:22 - Jacob (Israel) had twelve sons who became the twelve tribes.'"
		));
		questions.add(new Question(
			"What did Rachel steal from her father?",
			"Gold", "Household idols", "Sheep", "Jewelry",
			"B",
			"Genesis", "Hard", "Genesis 31:19 - 'And Rachel had stolen the images that were her father's.'"
		));
		questions.add(new Question(
			"How many pieces of silver was Joseph sold for?",
			"Ten", "Twenty", "Thirty", "Forty",
			"B",
			"Genesis", "Medium", "Genesis 37:28 - 'Then there passed by Midianites merchantmen; and they drew and lifted up Joseph out of the pit, and sold Joseph to the Ishmeelites for twenty pieces of silver.'"
		));
		questions.add(new Question(
			"What position did Joseph reach in Egypt?",
			"Priest", "Second to Pharaoh", "Military commander", "Tax collector",
			"B",
			"Genesis", "Easy", "Genesis 41:40 - 'Thou shalt be over my house, and according unto thy word shall all my people be ruled: only in the throne will I be greater than thou.'"
		));
		questions.add(new Question(
			"How old was Joseph when he was sold?",
			"12 years", "15 years", "17 years", "20 years",
			"C",
			"Genesis", "Medium", "Genesis 37:2 - 'Joseph, being seventeen years old, was feeding the flock with his brethren.'"
		));
		questions.add(new Question(
			"What did Jacob give Joseph?",
			"A sword", "A coat of many colors", "A ring", "Land",
			"B",
			"Genesis", "Easy", "Genesis 37:3 - 'And Israel loved Joseph more than all his children, because he was the son of his old age: and he made him a coat of many colours.'"
		));
		questions.add(new Question(
			"How old was Abraham when he died?",
			"120 years", "150 years", "175 years", "200 years",
			"C",
			"Genesis", "Hard", "Genesis 25:7 - 'And these are the days of the years of Abraham's life which he lived, an hundred threescore and fifteen years.'"
		));
		questions.add(new Question(
			"Who bought Joseph in Egypt?",
			"Pharaoh", "Potiphar", "A merchant", "A priest",
			"B",
			"Genesis", "Medium", "Genesis 39:1 - 'And Potiphar, an officer of Pharaoh, captain of the guard, an Egyptian, bought him of the hands of the Ishmeelites.'"
		));
	return questions;
}

private static List<Question> getExodusQuestions() {
	List<Question> questions = new ArrayList<>();
	questions.add(new Question(
		"Who led the Israelites out of Egypt?",
		"Aaron", "Moses", "Joshua", "Caleb",
		"B",
		"Exodus", "Easy", "Exodus 3:10 - 'Come now therefore, and I will send thee unto Pharaoh.'"
	));
	questions.add(new Question(
		"What was the first plague in Egypt?",
		"Frogs", "Locusts", "Water turned to blood", "Darkness",
		"C",
		"Exodus", "Medium", "Exodus 7:20 - 'And all the water that was in the river was turned to blood.'"
	));
	questions.add(new Question(
		"How many plagues were there in Egypt?",
		"Seven", "Nine", "Ten", "Twelve",
		"C",
		"Exodus", "Easy", "Exodus chapters 7-12 describe the ten plagues."
	));
	questions.add(new Question(
		"What did Moses' rod turn into?",
		"A fish", "A serpent", "A bird", "A tree",
		"B",
		"Exodus", "Easy", "Exodus 4:3 - 'And it became a serpent; and Moses fled from before it.'"
	));
	questions.add(new Question(
		"What sea did the Israelites cross?",
		"Mediterranean Sea", "Dead Sea", "Red Sea", "Sea of Galilee",
		"C",
		"Exodus", "Easy", "Exodus 14:21 - 'And Moses stretched out his hand over the sea.'"
	));
	questions.add(new Question(
		"How many commandments did God give Moses?",
		"Eight", "Nine", "Ten", "Twelve",
		"C",
		"Exodus", "Easy", "Exodus 20:1-17 lists the Ten Commandments."
	));
	questions.add(new Question(
		"On which mountain did Moses receive the law?",
		"Mount Ararat", "Mount Sinai", "Mount Carmel", "Mount Zion",
		"B",
		"Exodus", "Easy", "Exodus 19:20 - 'And the LORD came down upon mount Sinai.'"
	));
	questions.add(new Question(
		"What did the Israelites worship while Moses was on the mountain?",
		"A silver statue", "A golden calf", "A bronze serpent", "A wooden idol",
		"B",
		"Exodus", "Medium", "Exodus 32:4 - 'And he received them at their hand, and fashioned it with a graving tool, after he had made it a molten calf.'"
	));
	questions.add(new Question(
		"What covered the tabernacle by day?",
		"Fire", "A cloud", "Smoke", "Light",
		"B",
		"Exodus", "Medium", "Exodus 40:34 - 'Then a cloud covered the tent of the congregation.'"
	));
	questions.add(new Question(
		"Who was Moses' brother and spokesman?",
		"Joshua", "Caleb", "Aaron", "Miriam",
		"C",
		"Exodus", "Easy", "Exodus 4:14 - 'Is not Aaron the Levite thy brother?'"
	));
	return questions;
}
private static List<Question> getPsalmsQuestions() {
	List<Question> questions = new ArrayList<>();
	questions.add(new Question(
		"Who wrote most of the Psalms?",
		"Solomon", "David", "Moses", "Samuel",
		"B",  // FIXED: Was "David", now "B"
		"Psalms", "Easy", "David is credited with writing about half of the 150 Psalms."
	));
	questions.add(new Question(
		"What is the first word of Psalm 1?",
		"Praise", "Blessed", "O Lord", "Hallelujah",
		"B",  // FIXED: Was "Blessed", now "B"
		"Psalms", "Easy", "Psalm 1:1 - 'Blessed is the man that walketh not in the counsel of the ungodly.'"
	));
	questions.add(new Question(
		"'The Lord is my shepherd' begins which Psalm?",
		"Psalm 22", "Psalm 23", "Psalm 24", "Psalm 25",
		"B",  // FIXED: Was "Psalm 23", now "B"
		"Psalms", "Easy", "Psalm 23:1 - 'The LORD is my shepherd; I shall not want.'"
	));
	questions.add(new Question(
		"How many Psalms are there?",
		"100", "120", "150", "200",
		"C",  // FIXED: Was "150", now "C"
		"Psalms", "Easy", "The Book of Psalms contains 150 individual psalms."
	));
	questions.add(new Question(
		"Which Psalm starts with 'Make a joyful noise unto the Lord'?",
		"Psalm 98", "Psalm 99", "Psalm 100", "Psalm 101",
		"C",  // FIXED: Was "Psalm 100", now "C"
		"Psalms", "Medium", "Psalm 100:1 - 'Make a joyful noise unto the LORD, all ye lands.'"
	));
	questions.add(new Question(
		"What does 'Selah' mean in the Psalms?",
		"Amen", "Pause/Reflect", "Sing Louder", "The End",
		"B",  // FIXED: Was "Pause/Reflect", now "B"
		"Psalms", "Hard", "Selah appears 71 times in Psalms, likely meaning to pause and reflect."
	));
	questions.add(new Question(
		"Which Psalm is known as the 'Shepherd's Psalm'?",
		"Psalm 1", "Psalm 19", "Psalm 23", "Psalm 51",
		"C",  // FIXED: Was "Psalm 23", now "C"
		"Psalms", "Easy", "Psalm 23 begins 'The LORD is my shepherd' and is commonly called the Shepherd's Psalm."
	));
	questions.add(new Question(
		"In Psalm 119, what is the psalm about?",
		"God's creation", "God's word/law", "David's sins", "Temple worship",
		"B",  // FIXED: Was "God's word/law", now "B"
		"Psalms", "Medium", "Psalm 119 is an acrostic poem about the beauty and importance of God's law."
	));
	questions.add(new Question(
		"Which is the shortest Psalm?",
		"Psalm 117", "Psalm 23", "Psalm 1", "Psalm 150",
		"A",  // FIXED: Was "Psalm 117", now "A"
		"Psalms", "Hard", "Psalm 117 has only two verses, making it the shortest psalm."
	));
	questions.add(new Question(
		"'Weeping may endure for a night, but joy comes in the morning' is from which Psalm?",
		"Psalm 27", "Psalm 30", "Psalm 42", "Psalm 51",
		"B",  // FIXED: Was "Psalm 30", now "B"
		"Psalms", "Medium", "Psalm 30:5 - 'Weeping may endure for a night, but joy cometh in the morning.'"
	));
	return questions;
}
private static List<Question> getProverbsQuestions() {
	List<Question> questions = new ArrayList<>();
	questions.add(new Question(
		"Who wrote most of the book of Proverbs?",
		"David", "Solomon", "Moses", "Isaiah",
		"B",  // FIXED: Was "Solomon", now "B"
		"Proverbs", "Easy", "Proverbs 1:1 - 'The proverbs of Solomon the son of David, king of Israel.'"
	));
	questions.add(new Question(
		"'The fear of the Lord is the beginning of' what?",
		"Faith", "Wisdom", "Love", "Understanding",
		"B",  // FIXED: Was "Wisdom", now "B"
		"Proverbs", "Easy", "Proverbs 9:10 - 'The fear of the LORD is the beginning of wisdom.'"
	));
	questions.add(new Question(
		"'Trust in the Lord with all your heart and lean not on your own' what?",
		"Strength", "Understanding", "Wisdom", "Knowledge",
		"B",  // FIXED: Was "Understanding", now "B"
		"Proverbs", "Easy", "Proverbs 3:5 - 'Trust in the LORD with all thine heart; and lean not unto thine own understanding.'"
	));
	questions.add(new Question(
		"'A soft answer turns away' what?",
		"Enemies", "Wrath", "Evil", "Temptation",
		"B",  // FIXED: Was "Wrath", now "B"
		"Proverbs", "Easy", "Proverbs 15:1 - 'A soft answer turneth away wrath.'"
	));
	questions.add(new Question(
		"'Pride goes before' what?",
		"A fall", "Honor", "Wisdom", "Success",
		"A",  // FIXED: Was "A fall", now "A"
		"Proverbs", "Easy", "Proverbs 16:18 - 'Pride goeth before destruction, and an haughty spirit before a fall.'"
	));
	questions.add(new Question(
		"According to Proverbs, what does 'iron sharpen'?",
		"Gold", "Iron", "Steel", "Silver",
		"B",  // FIXED: Was "Iron", now "B"
		"Proverbs", "Medium", "Proverbs 27:17 - 'Iron sharpeneth iron; so a man sharpeneth the countenance of his friend.'"
	));
	questions.add(new Question(
		"'Train up a child in the way he should go, and when he is old' what will happen?",
		"He will be wise", "He will not depart from it", "He will be blessed", "He will prosper",
		"B",  // FIXED: Was "He will not depart from it", now "B"
		"Proverbs", "Medium", "Proverbs 22:6 - 'Train up a child in the way he should go: and when he is old, he will not depart from it.'"
	));
	questions.add(new Question(
		"What is 'more precious than rubies'?",
		"Gold", "Silver", "Wisdom", "Love",
		"C",  // FIXED: Was "Wisdom", now "C"
		"Proverbs", "Medium", "Proverbs 8:11 - 'For wisdom is better than rubies.'"
	));
	questions.add(new Question(
		"'The righteous man walks in his' what?",
		"Integrity", "Strength", "Faith", "Power",
		"A",  // FIXED: Was "Integrity", now "A"
		"Proverbs", "Medium", "Proverbs 20:7 - 'The just man walketh in his integrity.'"
	));
	questions.add(new Question(
		"'Where there is no vision, the people' what?",
		"Suffer", "Perish", "Fail", "Wander",
		"B",  // FIXED: Was "Perish", now "B"
		"Proverbs", "Medium", "Proverbs 29:18 - 'Where there is no vision, the people perish.'"
	));
	return questions;
}

private static List<Question> getKingsQuestions() {
	List<Question> questions = new ArrayList<>();
	questions.add(new Question(
		"Who was the first king of Israel?",
		"David", "Solomon", "Saul", "Samuel",
		"C",  // FIXED: Was "Saul", now "C"
		"1 Kings", "Easy", "1 Samuel 10:1 - Samuel anointed Saul as the first king of Israel."
	));
	questions.add(new Question(
		"Who succeeded King David?",
		"Saul", "Solomon", "Absalom", "Jonathan",
		"B",  // FIXED: Was "Solomon", now "B"
		"1 Kings", "Easy", "1 Kings 1:39 - 'And Zadok the priest took an horn of oil out of the tabernacle, and anointed Solomon.'"
	));
	questions.add(new Question(
		"What did Solomon ask God for?",
		"Long life", "Riches", "Wisdom", "Victory in battle",
		"C",  // FIXED: Was "Wisdom", now "C"
		"1 Kings", "Easy", "1 Kings 3:9 - 'Give therefore thy servant an understanding heart to judge thy people.'"
	));
	questions.add(new Question(
		"How many years did it take to build Solomon's temple?",
		"Three", "Five", "Seven", "Ten",
		"C",  // FIXED: Was "Seven", now "C"
		"1 Kings", "Medium", "1 Kings 6:38 - 'So was he seven years in building it.'"
	));
	questions.add(new Question(
		"Which queen came to test Solomon's wisdom?",
		"Queen of Egypt", "Queen of Sheba", "Queen of Babylon", "Queen of Persia",
		"B",  // FIXED: Was "Queen of Sheba", now "B"
		"1 Kings", "Easy", "1 Kings 10:1 - 'And when the queen of Sheba heard of the fame of Solomon.'"
	));
	questions.add(new Question(
		"Who was the prophet that confronted King Ahab?",
		"Isaiah", "Jeremiah", "Elijah", "Elisha",
		"C",  // FIXED: Was "Elijah", now "C"
		"1 Kings", "Easy", "1 Kings 18:1 - 'And it came to pass after many days, that the word of the LORD came to Elijah.'"
	));
	questions.add(new Question(
		"On which mountain did Elijah challenge the prophets of Baal?",
		"Mount Sinai", "Mount Carmel", "Mount Horeb", "Mount Zion",
		"B",  // FIXED: Was "Mount Carmel", now "B"
		"1 Kings", "Medium", "1 Kings 18:19 - 'Now therefore send, and gather to me all Israel unto mount Carmel.'"
	));
	questions.add(new Question(
		"How many times did Elijah's servant look for rain clouds?",
		"Three", "Five", "Seven", "Ten",
		"C",  // FIXED: Was "Seven", now "C"
		"1 Kings", "Hard", "1 Kings 18:43 - 'And he said, Go again seven times.'"
	));
	questions.add(new Question(
		"Who succeeded Elijah as prophet?",
		"Isaiah", "Elisha", "Jeremiah", "Samuel",
		"B",  // FIXED: Was "Elisha", now "B"
		"1 Kings", "Easy", "2 Kings 2:9 - 'And it came to pass, when they were gone over, that Elijah said unto Elisha.'"
	));
	questions.add(new Question(
		"What was King Solomon's father's name?",
		"Saul", "Samuel", "David", "Jesse",
		"C",  // FIXED: Was "David", now "C"
		"1 Kings", "Easy", "1 Kings 1:13 - 'Go and get thee in unto king David.'"
	));
	return questions;
}

private static List<Question> getMatthewQuestions() {
	List<Question> questions = new ArrayList<>();
	questions.add(new Question(
		"What were the names of Jesus' earthly parents?",
		"John and Mary", "Joseph and Mary", "James and Sarah", "Peter and Martha",
		"B",  // FIXED: Was "Joseph and Mary", now "B"
		"Matthew", "Easy", "Matthew 1:16 - 'And Jacob begat Joseph the husband of Mary, of whom was born Jesus.'"
	));
	questions.add(new Question(
		"In what city was Jesus born?",
		"Jerusalem", "Nazareth", "Bethlehem", "Capernaum",
		"C",  // FIXED: Was "Bethlehem", now "C"
		"Matthew", "Easy", "Matthew 2:1 - 'Now when Jesus was born in Bethlehem of Judaea.'"
	));
	questions.add(new Question(
		"How many wise men came to see baby Jesus?",
		"Two", "Three", "Four", "The Bible doesn't say",
		"D",  // FIXED: Was "The Bible doesn't say", now "D"
		"Matthew", "Hard", "Matthew 2:1 mentions 'wise men' but doesn't specify the number."
	));
	questions.add(new Question(
		"Who baptized Jesus?",
		"Peter", "John the Baptist", "Paul", "James",
		"B",  // FIXED: Was "John the Baptist", now "B"
		"Matthew", "Easy", "Matthew 3:13 - 'Then cometh Jesus from Galilee to Jordan unto John, to be baptized of him.'"
	));
	questions.add(new Question(
		"How many days was Jesus tempted in the wilderness?",
		"30", "40", "50", "70",
		"B",  // FIXED: Was "40", now "B"
		"Matthew", "Easy", "Matthew 4:2 - 'And when he had fasted forty days and forty nights.'"
	));
	questions.add(new Question(
		"What was Matthew's other name?",
		"Bartholomew", "Levi", "Simon", "Thomas",
		"B",  // FIXED: Was "Levi", now "B"
		"Matthew", "Medium", "Matthew 9:9 - 'And as Jesus passed forth from thence, he saw a man, named Matthew, sitting at the receipt of custom.'"
	));
	questions.add(new Question(
		"In the Sermon on the Mount, Jesus said 'Blessed are the' what 'for they shall inherit the earth'?",
		"Pure in heart", "Peacemakers", "Meek", "Merciful",
		"C",  // FIXED: Was "Meek", now "C"
		"Matthew", "Medium", "Matthew 5:5 - 'Blessed are the meek: for they shall inherit the earth.'"
	));
	questions.add(new Question(
		"What did Jesus say we cannot serve along with God?",
		"Satan", "Mammon", "The world", "Ourselves",
		"B",  // FIXED: Was "Mammon", now "B"
		"Matthew", "Medium", "Matthew 6:24 - 'Ye cannot serve God and mammon.'"
	));
	questions.add(new Question(
		"According to Jesus, what should we seek first?",
		"Happiness", "The kingdom of God", "Peace", "Love",
		"B",  // FIXED: Was "The kingdom of God", now "B"
		"Matthew", "Easy", "Matthew 6:33 - 'But seek ye first the kingdom of God, and his righteousness.'"
	));
	questions.add(new Question(
		"How many disciples did Jesus choose?",
		"10", "11", "12", "13",
		"C",  // FIXED: Was "12", now "C"
		"Matthew", "Easy", "Matthew 10:1 - 'And when he had called unto him his twelve disciples.'"
	));
	return questions;
}

private static List<Question> getJohnQuestions() {
	List<Question> questions = new ArrayList<>();
	questions.add(new Question(
		"How does the Gospel of John begin?",
		"'The book of the generation'", "'In the beginning was the Word'", "'Now it came to pass'", "'The former treatise'",
		"B",  // FIXED: Was "'In the beginning was the Word'", now "B"
		"John", "Easy", "John 1:1 - 'In the beginning was the Word, and the Word was with God, and the Word was God.'"
	));
	questions.add(new Question(
		"What was Jesus' first miracle?",
		"Healing a blind man", "Walking on water", "Turning water into wine", "Feeding 5000",
		"C",  // FIXED: Was "Turning water into wine", now "C"
		"John", "Easy", "John 2:11 - 'This beginning of miracles did Jesus in Cana of Galilee.'"
	));
	questions.add(new Question(
		"To whom did Jesus say 'You must be born again'?",
		"Peter", "Nicodemus", "Thomas", "Philip",
		"B",  // FIXED: Was "Nicodemus", now "B"
		"John", "Easy", "John 3:3 - 'Jesus answered and said unto him, Verily, verily, I say unto thee, Except a man be born again.'"
	));
	questions.add(new Question(
		"Complete this famous verse: 'For God so loved the world that he gave his only begotten Son, that whosoever believes in him should not perish but have' what?",
		"Peace", "Joy", "Everlasting life", "Forgiveness",
		"C",  // FIXED: Was "Everlasting life", now "C"
		"John", "Easy", "John 3:16 - 'For God so loved the world, that he gave his only begotten Son, that whosoever believeth in him should not perish, but have everlasting life.'"
	));
	questions.add(new Question(
		"Jesus said 'I am the bread of' what?",
		"Heaven", "Life", "God", "Truth",
		"B",  // FIXED: Was "Life", now "B"
		"John", "Easy", "John 6:35 - 'And Jesus said unto them, I am the bread of life.'"
	));
	questions.add(new Question(
		"Who said 'My Lord and my God' when he saw Jesus after the resurrection?",
		"Peter", "John", "Thomas", "James",
		"C",  // FIXED: Was "Thomas", now "C"
		"John", "Medium", "John 20:28 - 'And Thomas answered and said unto him, My Lord and my God.'"
	));
	questions.add(new Question(
		"Jesus said 'I am the way, the truth, and the' what?",
		"Light", "Life", "Love", "Lord",
		"B",  // FIXED: Was "Life", now "B"
		"John", "Easy", "John 14:6 - 'Jesus saith unto him, I am the way, the truth, and the life.'"
	));
	questions.add(new Question(
		"What did Jesus write on the ground?",
		"The Ten Commandments", "The woman's sins", "The Bible doesn't say", "A warning",
		"C",  // FIXED: Was "The Bible doesn't say", now "C"
		"John", "Hard", "John 8:6-8 mentions Jesus writing but doesn't specify what he wrote."
	));
	questions.add(new Question(
		"Jesus said 'Before Abraham was, I' what?",
		"Existed", "Am", "Lived", "Was",
		"B",  // FIXED: Was "Am", now "B"
		"John", "Medium", "John 8:58 - 'Jesus said unto them, Verily, verily, I say unto you, Before Abraham was, I am.'"
	));
	questions.add(new Question(
		"What is the shortest verse in the Bible?",
		"God is love", "Jesus wept", "Be strong", "Pray always",
		"B",  // FIXED: Was "Jesus wept", now "B"
		"John", "Easy", "John 11:35 - 'Jesus wept.' This is the shortest verse in the Bible."
	));
	return questions;
}

private static List<Question> getActsQuestions() {
		List<Question> questions = new ArrayList<>();
		questions.add(new Question(
			"Who wrote the book of Acts?",
			"Paul", "Luke", "Peter", "John",
			"B",  // FIXED: Was "Luke", now "B"
			"Acts", "Medium", "Acts 1:1 - Luke addresses Theophilus, as he did in his Gospel."
		));
		questions.add(new Question(
			"On what day did the Holy Spirit come upon the disciples?",
			"Easter", "Christmas", "Pentecost", "Passover",
			"C",  // FIXED: Was "Pentecost", now "C"
			"Acts", "Easy", "Acts 2:1 - 'And when the day of Pentecost was fully come.'"
		));
		questions.add(new Question(
			"How many people were added to the church on the day of Pentecost?",
			"1000", "2000", "3000", "5000",
			"C",  // FIXED: Was "3000", now "C"
			"Acts", "Medium", "Acts 2:41 - 'Then they that gladly received his word were baptized: and the same day there were added unto them about three thousand souls.'"
		));
		questions.add(new Question(
			"Who was the first Christian martyr?",
			"Peter", "Paul", "Stephen", "James",
			"C",  // FIXED: Was "Stephen", now "C"
			"Acts", "Easy", "Acts 7:60 - Stephen was stoned to death, becoming the first Christian martyr."
		));
		questions.add(new Question(
			"What was Paul's name before his conversion?",
			"Simon", "Saul", "Samuel", "Solomon",
			"B",  // FIXED: Was "Saul", now "B"
			"Acts", "Easy", "Acts 9:1 - 'And Saul, yet breathing out threatenings and slaughter against the disciples.'"
		));
		questions.add(new Question(
			"On what road was Paul converted?",
			"Road to Jerusalem", "Road to Damascus", "Road to Antioch", "Road to Rome",
			"B",  // FIXED: Was "Road to Damascus", now "B"
			"Acts", "Easy", "Acts 9:3 - 'And as he journeyed, he came near Damascus.'"
		));
		questions.add(new Question(
			"Who was Paul's companion on his first missionary journey?",
			"Silas", "Timothy", "Barnabas", "Luke",
			"C",  // FIXED: Was "Barnabas", now "C"
			"Acts", "Medium", "Acts 13:2 - 'Separate me Barnabas and Saul for the work whereunto I have called them.'"
		));
		questions.add(new Question(
			"In what city were believers first called Christians?",
			"Jerusalem", "Antioch", "Damascus", "Rome",
			"B",  // FIXED: Was "Antioch", now "B"
			"Acts", "Medium", "Acts 11:26 - 'And the disciples were called Christians first in Antioch.'"
		));
		questions.add(new Question(
			"Who fell asleep during Paul's long sermon and fell out a window?",
			"Timothy", "Eutychus", "Silas", "Barnabas",
			"B",  // FIXED: Was "Eutychus", now "B"
			"Acts", "Hard", "Acts 20:9 - 'And there sat in a window a certain young man named Eutychus.'"
		));
		questions.add(new Question(
			"Paul was bitten by what kind of animal on the island of Malta?",
			"Spider", "Scorpion", "Snake", "Lizard",
			"C",  // FIXED: Was "Snake", now "C"
			"Acts", "Medium", "Acts 28:3 - 'And when Paul had gathered a bundle of sticks, and laid them on the fire, there came a viper out of the heat, and fastened on his hand.'"
		));
		return questions;
	}
	
	private static List<Question> getRomansQuestions() {
		List<Question> questions = new ArrayList<>();
		questions.add(new Question(
			"Who wrote the book of Romans?",
			"Peter", "Paul", "James", "John",
			"B",  // FIXED: Was "Paul", now "B"
			"Romans", "Easy", "Romans 1:1 - 'Paul, a servant of Jesus Christ, called to be an apostle.'"
		));
		questions.add(new Question(
			"According to Romans, all have done what and fall short of the glory of God?",
			"Failed", "Sinned", "Erred", "Stumbled",
			"B",  // FIXED: Was "Sinned", now "B"
			"Romans", "Easy", "Romans 3:23 - 'For all have sinned, and come short of the glory of God.'"
		));
		questions.add(new Question(
			"What is the wages of sin?",
			"Suffering", "Death", "Punishment", "Separation",
			"B",  // FIXED: Was "Death", now "B"
			"Romans", "Easy", "Romans 6:23 - 'For the wages of sin is death; but the gift of God is eternal life.'"
		));
		questions.add(new Question(
			"According to Romans 8:28, all things work together for good to whom?",
			"Everyone", "The righteous", "Those who love God", "The faithful",
			"C",  // FIXED: Was "Those who love God", now "C"
			"Romans", "Easy", "Romans 8:28 - 'And we know that all things work together for good to them that love God.'"
		));
		questions.add(new Question(
			"Complete: 'If God be for us, who can be' what?",
			"Against us", "With us", "Above us", "Before us",
			"A",  // FIXED: Was "Against us", now "A"
			"Romans", "Easy", "Romans 8:31 - 'What shall we then say to these things? If God be for us, who can be against us?'"
		));
		questions.add(new Question(
			"According to Romans, faith comes by what?",
			"Hearing", "Seeing", "Believing", "Praying",
			"A",  // FIXED: Was "Hearing", now "A"
			"Romans", "Medium", "Romans 10:17 - 'So then faith cometh by hearing, and hearing by the word of God.'"
		));
		questions.add(new Question(
			"Paul says we should present our bodies as a living what?",
			"Offering", "Sacrifice", "Gift", "Service",
			"B",  // FIXED: Was "Sacrifice", now "B"
			"Romans", "Medium", "Romans 12:1 - 'I beseech you therefore, brethren, by the mercies of God, that ye present your bodies a living sacrifice.'"
		));
		questions.add(new Question(
			"According to Romans, love does what to a neighbor?",
			"Blesses", "Helps", "No harm", "Forgives",
			"C",  // FIXED: Was "No harm", now "C"
			"Romans", "Medium", "Romans 13:10 - 'Love worketh no ill to his neighbour: therefore love is the fulfilling of the law.'"
		));
		questions.add(new Question(
			"Paul says he is not ashamed of what?",
			"His past", "The cross", "The gospel", "His calling",
			"C",  // FIXED: Was "The gospel", now "C"
			"Romans", "Easy", "Romans 1:16 - 'For I am not ashamed of the gospel of Christ.'"
		));
		questions.add(new Question(
			"According to Romans, how are we justified?",
			"By works", "By faith", "By love", "By obedience",
			"B",  // FIXED: Was "By faith", now "B"
			"Romans", "Easy", "Romans 5:1 - 'Therefore being justified by faith, we have peace with God.'"
		));
		return questions;
	}
	
	private static List<Question> getCorinthiansQuestions() {
		List<Question> questions = new ArrayList<>();
		questions.add(new Question(
			"Who wrote 1 Corinthians?",
			"Peter", "Paul", "James", "John",
			"B",  // FIXED: Was "Paul", now "B"
			"1 Corinthians", "Easy", "1 Corinthians 1:1 - 'Paul, called to be an apostle of Jesus Christ.'"
		));
		questions.add(new Question(
			"According to 1 Corinthians 13, what is the greatest of faith, hope, and love?",
			"Faith", "Hope", "Love", "All are equal",
			"C",  // FIXED: Was "Love", now "C"
			"1 Corinthians", "Easy", "1 Corinthians 13:13 - 'And now abideth faith, hope, charity, these three; but the greatest of these is charity.'"
		));
		questions.add(new Question(
			"Paul says our body is the temple of what?",
			"God", "The Holy Spirit", "Christ", "Love",
			"B",  // FIXED: Was "The Holy Spirit", now "B"
			"1 Corinthians", "Medium", "1 Corinthians 6:19 - 'What? know ye not that your body is the temple of the Holy Ghost.'"
		));
		questions.add(new Question(
			"According to Paul, love is not what?",
			"Patient", "Puffed up", "Kind", "Hopeful",
			"B",  // FIXED: Was "Puffed up", now "B"
			"1 Corinthians", "Medium", "1 Corinthians 13:4 - 'Charity suffereth long, and is kind; charity envieth not; charity vaunteth not itself, is not puffed up.'"
		));
		questions.add(new Question(
			"'When I was a child, I spoke as a child, I understood as a child, I thought as a child: but when I became a man, I put away' what?",
			"Childish things", "Childish ways", "Childish thoughts", "Childish games",
			"A",  // FIXED: Was "Childish things", now "A"
			"1 Corinthians", "Medium", "1 Corinthians 13:11 - 'When I was a child, I spake as a child, I understood as a child, I thought as a child: but when I became a man, I put away childish things.'"
		));
		questions.add(new Question(
			"Paul says we see through a glass, how?",
			"Clearly", "Darkly", "Brightly", "Slowly",
			"B",  // FIXED: Was "Darkly", now "B"
			"1 Corinthians", "Medium", "1 Corinthians 13:12 - 'For now we see through a glass, darkly.'"
		));
		questions.add(new Question(
			"According to Paul, what will not inherit the kingdom of God?",
			"The poor", "The unrighteous", "The weak", "The foolish",
			"B",  // FIXED: Was "The unrighteous", now "B"
			"1 Corinthians", "Medium", "1 Corinthians 6:9 - 'Know ye not that the unrighteous shall not inherit the kingdom of God?'"
		));
		questions.add(new Question(
			"Paul became all things to all men that he might do what?",
			"Please them", "Save some", "Teach them", "Help them",
			"B",  // FIXED: Was "Save some", now "B"
			"1 Corinthians", "Medium", "1 Corinthians 9:22 - 'I am made all things to all men, that I might by all means save some.'"
		));
		questions.add(new Question(
			"What does Paul say about speaking in tongues without an interpreter?",
			"It's encouraged", "Keep silent in church", "Speak softly", "Only on Sunday",
			"B",  // FIXED: Was "Keep silent in church", now "B"
			"1 Corinthians", "Hard", "1 Corinthians 14:28 - 'But if there be no interpreter, let him keep silence in the church.'"
		));
		questions.add(new Question(
			"According to Paul, in what were the Corinthians enriched?",
			"Wealth and power", "Knowledge and utterance", "Faith and love", "Hope and joy",
			"B",  // FIXED: Was "Knowledge and utterance", now "B"
			"1 Corinthians", "Hard", "1 Corinthians 1:5 - 'That in every thing ye are enriched by him, in all utterance, and in all knowledge.'"
		));
	return questions;
}

private static List<Question> getRevelationQuestions() {
		List<Question> questions = new ArrayList<>();
		questions.add(new Question(
			"Who wrote the book of Revelation?",
			"Paul", "Peter", "John", "James",
			"C",  // FIXED: Was "John", now "C"
			"Revelation", "Easy", "Revelation 1:1 - 'The Revelation of Jesus Christ, which God gave unto him, to shew unto his servants things which must shortly come to pass; and he sent and signified it by his angel unto his servant John.'"
		));
		questions.add(new Question(
			"To how many churches did John write in Revelation?",
			"Five", "Six", "Seven", "Eight",
			"C",  // FIXED: Was "Seven", now "C"
			"Revelation", "Easy", "Revelation 1:4 - John wrote to the seven churches in Asia."
		));
		questions.add(new Question(
			"What was the first church mentioned in Revelation?",
			"Smyrna", "Ephesus", "Pergamos", "Thyatira",
			"B",  // FIXED: Was "Ephesus", now "B"
			"Revelation", "Easy", "Revelation 2:1 - 'Unto the angel of the church of Ephesus write.'"
		));
		questions.add(new Question(
			"What did John see in the right hand of Him who sat on the throne?",
			"A sword", "A scroll", "A crown", "A key",
			"B",  // FIXED: Was "A scroll", now "B"
			"Revelation", "Medium", "Revelation 5:1 - 'And I saw in the right hand of him that sat on the throne a book written within and on the backside, sealed with seven seals.'"
		));
		questions.add(new Question(
			"How many seals were on the scroll?",
			"Five", "Six", "Seven", "Twelve",
			"C",  // FIXED: Was "Seven", now "C"
			"Revelation", "Easy", "Revelation 5:1 - 'sealed with seven seals.'"
		));
		questions.add(new Question(
			"What color was the first horse in Revelation?",
			"Red", "Black", "Pale", "White",
			"D",  // FIXED: Was "White", now "D"
			"Revelation", "Medium", "Revelation 6:2 - 'And I saw, and behold a white horse.'"
		));
		questions.add(new Question(
			"How many people will be sealed from each tribe of Israel?",
			"10,000", "12,000", "24,000", "144,000",
			"B",  // FIXED: Was "12,000", now "B"
			"Revelation", "Hard", "Revelation 7:4-8 - 12,000 from each of the twelve tribes, totaling 144,000."
		));
		questions.add(new Question(
			"What is the number of the beast?",
			"616", "666", "777", "888",
			"B",  // FIXED: Was "666", now "B"
			"Revelation", "Easy", "Revelation 13:18 - 'Here is wisdom. Let him that hath understanding count the number of the beast: for it is the number of a man; and his number is Six hundred threescore and six.'"
		));
		questions.add(new Question(
			"What are the names of the two witnesses?",
			"Moses and Elijah", "Enoch and Elijah", "The Bible doesn't say", "Peter and Paul",
			"C",  // FIXED: Was "The Bible doesn't say", now "C"
			"Revelation", "Hard", "Revelation 11 mentions two witnesses but doesn't name them specifically."
		));
		questions.add(new Question(
			"What is the name of the final battle?",
			"Armageddon", "Megiddo", "Gog and Magog", "The Great War",
			"A",  // FIXED: Was "Armageddon", now "A"
			"Revelation", "Medium", "Revelation 16:16 - 'And he gathered them together into a place called in the Hebrew tongue Armageddon.'"
		));
		return questions;
	}
	
	private static List<Question> getProphecyQuestions() {
		List<Question> questions = new ArrayList<>();
		questions.add(new Question(
			"Which prophet was swallowed by a great fish?",
			"Jeremiah", "Jonah", "Joel", "Hosea",
			"B",  // FIXED: Was "Jonah", now "B"
			"Prophecy", "Easy", "Jonah 1:17 - 'Now the LORD had prepared a great fish to swallow up Jonah.'"
		));
		questions.add(new Question(
			"How many days was Jonah in the belly of the fish?",
			"Two", "Three", "Seven", "Forty",
			"B",  // FIXED: Was "Three", now "B"
			"Prophecy", "Easy", "Jonah 1:17 - 'And Jonah was in the belly of the fish three days and three nights.'"
		));
		questions.add(new Question(
			"Which prophet confronted King David about his sin with Bathsheba?",
			"Samuel", "Nathan", "Gad", "Isaiah",
			"B",  // FIXED: Was "Nathan", now "B"
			"Prophecy", "Medium", "2 Samuel 12:1 - 'And the LORD sent Nathan unto David.'"
		));
		questions.add(new Question(
			"Which prophet was taken up to heaven in a whirlwind?",
			"Elijah", "Elisha", "Enoch", "Moses",
			"A",  // FIXED: Was "Elijah", now "A"
			"Prophecy", "Easy", "2 Kings 2:11 - 'And it came to pass, as they still went on, and talked, that, behold, there appeared a chariot of fire, and horses of fire, and parted them both asunder; and Elijah went up by a whirlwind into heaven.'"
		));
		questions.add(new Question(
			"Which prophet had a vision of the valley of dry bones?",
			"Isaiah", "Jeremiah", "Ezekiel", "Daniel",
			"C",  // FIXED: Was "Ezekiel", now "C"
			"Prophecy", "Medium", "Ezekiel 37:1 - 'The hand of the LORD was upon me, and carried me out in the spirit of the LORD, and set me down in the midst of the valley which was full of bones.'"
		));
		questions.add(new Question(
			"Which prophet interpreted dreams for King Nebuchadnezzar?",
			"Isaiah", "Jeremiah", "Ezekiel", "Daniel",
			"D",  // FIXED: Was "Daniel", now "D"
			"Prophecy", "Easy", "Daniel 2:19 - 'Then was the secret revealed unto Daniel in a night vision.'"
		));
		questions.add(new Question(
			"Which prophet married a prostitute as a symbol of Israel's unfaithfulness?",
			"Hosea", "Joel", "Amos", "Micah",
			"A",  // FIXED: Was "Hosea", now "A"
			"Prophecy", "Hard", "Hosea 1:2 - 'Go, take unto thee a wife of whoredoms.'"
		));
		questions.add(new Question(
			"Which prophet prophesied about the Messiah being born in Bethlehem?",
			"Isaiah", "Jeremiah", "Micah", "Malachi",
			"C",  // FIXED: Was "Micah", now "C"
			"Prophecy", "Medium", "Micah 5:2 - 'But thou, Bethlehem Ephratah, though thou be little among the thousands of Judah, yet out of thee shall he come forth unto me that is to be ruler in Israel.'"
		));
		questions.add(new Question(
			"Which prophet saw the Lord 'high and lifted up' in the temple?",
			"Isaiah", "Jeremiah", "Ezekiel", "Daniel",
			"A",  // FIXED: Was "Isaiah", now "A"
			"Prophecy", "Easy", "Isaiah 6:1 - 'In the year that king Uzziah died I saw also the Lord sitting upon a throne, high and lifted up.'"
		));
		questions.add(new Question(
			"Which is the longest prophetic book in the Old Testament?",
			"Isaiah", "Jeremiah", "Ezekiel", "Daniel",
			"B",  // FIXED: Was "Jeremiah", now "B"
			"Prophecy", "Hard", "The book of Jeremiah contains 52 chapters, making it the longest prophetic book."
		));
		return questions;
	}
	
	private static List<Question> getDefaultQuestions(int count) {
		List<Question> questions = new ArrayList<>();
		questions.add(new Question(
			"How many books are in the Bible?",
			"64", "65", "66", "67",
			"C",  // FIXED: Was "66", now "C"
			"General", "Easy", "The Bible contains 39 Old Testament books and 27 New Testament books."
		));
		questions.add(new Question(
			"What is the first book of the Bible?",
			"Exodus", "Genesis", "Leviticus", "Numbers",
			"B",  // FIXED: Was "Genesis", now "B"
			"General", "Easy", "Genesis is the first book of both the Bible and the Old Testament."
		));
		questions.add(new Question(
			"What is the last book of the Bible?",
			"Jude", "3 John", "Revelation", "Hebrews",
			"C",  // FIXED: Was "Revelation", now "C"
			"General", "Easy", "Revelation is the final book of the New Testament and the Bible."
		));
		questions.add(new Question(
			"How many authors wrote the Bible?",
			"Around 40", "Exactly 50", "Around 60", "Exactly 70",
			"A",  // FIXED: Was "Around 40", now "A"
			"General", "Medium", "Approximately 40 different authors wrote the books of the Bible over about 1,500 years."
		));
		questions.add(new Question(
			"Which language was most of the Old Testament originally written in?",
			"Greek", "Aramaic", "Hebrew", "Latin",
			"C",  // FIXED: Was "Hebrew", now "C"
			"General", "Medium", "Most of the Old Testament was written in Hebrew, with some portions in Aramaic."
		));
		questions.add(new Question(
			"Which language was the New Testament originally written in?",
			"Hebrew", "Aramaic", "Greek", "Latin",
			"C",  // FIXED: Was "Greek", now "C"
			"General", "Medium", "The New Testament was originally written in Koine Greek."
		));
		questions.add(new Question(
			"How many chapters are in the book of Psalms?",
			"100", "120", "150", "200",
			"C",  // FIXED: Was "150", now "C"
			"General", "Easy", "The book of Psalms contains 150 chapters (individual psalms)."
		));
		questions.add(new Question(
			"What does 'Bible' mean?",
			"Holy Word", "Sacred Text", "Books", "God's Message",
			"C",  // FIXED: Was "Books", now "C"
			"General", "Medium", "The word 'Bible' comes from the Greek word 'biblia' meaning 'books.'"
		));
		questions.add(new Question(
			"How many years did it take to write the entire Bible?",
			"About 1,000", "About 1,500", "About 2,000", "About 500",
			"B",  // FIXED: Was "About 1,500", now "B"
			"General", "Hard", "The Bible was written over approximately 1,500 years by about 40 different authors."
		));
		questions.add(new Question(
			"What is the shortest book in the Bible?",
			"Philemon", "2 John", "3 John", "Jude",
			"B",  // FIXED: Was "2 John", now "B"
			"General", "Hard", "2 John has only 13 verses, making it the shortest book in the Bible."
		));
		
		// Return the requested count, or all if count is larger
		return questions.subList(0, Math.min(count, questions.size()));
	}
}