package com.ahmad.wordquest.data

data class WordItem(
    val english: String,
    val persian: String
)

data class Topic(
    val id: Int,
    val title: String,       // Persian title shown in UI
    val words: List<WordItem>,
    // A short adventure-mode dialogue node using words from this topic
    val storyPrompt: String,
    val storyChoices: List<StoryChoice>
)

data class StoryChoice(
    val englishText: String,
    val persianText: String,
    val isCorrect: Boolean
)

// Vocabulary organized by Ahmad's 20-topic A1 curriculum.
val topics: List<Topic> = listOf(
    Topic(
        1, "سلام و احوال‌پرسی",
        listOf(
            WordItem("Hello", "سلام"),
            WordItem("Good morning", "صبح بخیر"),
            WordItem("How are you?", "حالت چطوره؟"),
            WordItem("Nice to meet you", "از آشناییت خوشحالم"),
            WordItem("Goodbye", "خداحافظ")
        ),
        "A stranger walks up to you and says: \"Hello! How are you?\"",
        listOf(
            StoryChoice("I'm fine, thank you.", "خوبم، ممنون.", true),
            StoryChoice("Banana purple.", "موز بنفش.", false),
            StoryChoice("Goodbye forest.", "خداحافظ جنگل.", false)
        )
    ),
    Topic(
        2, "معرفی خود",
        listOf(
            WordItem("My name is...", "اسم من ... است"),
            WordItem("I am from...", "من اهل ... هستم"),
            WordItem("I am a student", "من دانش‌آموزم"),
            WordItem("I live in...", "من در ... زندگی می‌کنم"),
            WordItem("Nice to meet you", "خوشوقتم")
        ),
        "Someone new asks: \"What is your name?\"",
        listOf(
            StoryChoice("My name is Ahmad.", "اسم من احمده.", true),
            StoryChoice("Table window.", "میز پنجره.", false),
            StoryChoice("I am from Tuesday.", "من اهل سه‌شنبه هستم.", false)
        )
    ),
    Topic(
        3, "اعداد و سن",
        listOf(
            WordItem("One, two, three", "یک، دو، سه"),
            WordItem("How old are you?", "چند سالته؟"),
            WordItem("I am 16 years old", "من ۱۶ ساله‌ام"),
            WordItem("Ten", "ده"),
            WordItem("Twenty", "بیست")
        ),
        "A new friend asks: \"How old are you?\"",
        listOf(
            StoryChoice("I am 16 years old.", "من ۱۶ ساله‌ام.", true),
            StoryChoice("I am blue.", "من آبی هستم.", false),
            StoryChoice("Chair five kitchen.", "صندلی پنج آشپزخانه.", false)
        )
    ),
    Topic(
        4, "فعل have/has",
        listOf(
            WordItem("I have a book", "من یک کتاب دارم"),
            WordItem("She has a car", "او یک ماشین دارد"),
            WordItem("Do you have...?", "آیا ... داری؟"),
            WordItem("I don't have", "ندارم"),
            WordItem("They have", "آن‌ها دارند")
        ),
        "Your friend asks: \"Do you have a pen?\"",
        listOf(
            StoryChoice("Yes, I have a pen.", "بله، یک خودکار دارم.", true),
            StoryChoice("Cat window run.", "گربه پنجره دویدن.", false),
            StoryChoice("She yesterday tomorrow.", "او دیروز فردا.", false)
        )
    ),
    Topic(
        5, "روزمره",
        listOf(
            WordItem("I wake up", "بیدار می‌شوم"),
            WordItem("I go to school", "به مدرسه می‌روم"),
            WordItem("I study", "درس می‌خوانم"),
            WordItem("I sleep", "می‌خوابم"),
            WordItem("Every day", "هر روز")
        ),
        "A friend asks: \"What do you do every day?\"",
        listOf(
            StoryChoice("I go to school and study.", "به مدرسه می‌روم و درس می‌خوانم.", true),
            StoryChoice("Elephant purple sing.", "فیل بنفش آواز.", false),
            StoryChoice("Table sleep run five.", "میز خواب دویدن پنج.", false)
        )
    ),
    Topic(
        6, "علایق",
        listOf(
            WordItem("I like...", "من ... را دوست دارم"),
            WordItem("I love programming", "برنامه‌نویسی را دوست دارم"),
            WordItem("I don't like...", "من ... را دوست ندارم"),
            WordItem("My hobby is...", "سرگرمی من ... است"),
            WordItem("Favorite", "مورد علاقه")
        ),
        "Someone asks: \"What do you like?\"",
        listOf(
            StoryChoice("I like programming.", "برنامه‌نویسی را دوست دارم.", true),
            StoryChoice("Umbrella seven jump.", "چتر هفت پریدن.", false),
            StoryChoice("Yesterday chair blue.", "دیروز صندلی آبی.", false)
        )
    ),
    Topic(
        7, "آب و هوا",
        listOf(
            WordItem("It's sunny", "آفتابیه"),
            WordItem("It's raining", "بارونه"),
            WordItem("It's cold", "سرده"),
            WordItem("It's hot", "گرمه"),
            WordItem("What's the weather like?", "هوا چطوره؟")
        ),
        "Your friend looks outside and asks: \"What's the weather like today?\"",
        listOf(
            StoryChoice("It's sunny today.", "امروز آفتابیه.", true),
            StoryChoice("Book seven purple.", "کتاب هفت بنفش.", false),
            StoryChoice("She book yesterday.", "او کتاب دیروز.", false)
        )
    ),
    Topic(
        8, "غذا",
        listOf(
            WordItem("I'm hungry", "گرسنمه"),
            WordItem("Bread", "نان"),
            WordItem("Water", "آب"),
            WordItem("I want to eat", "می‌خوام غذا بخورم"),
            WordItem("Delicious", "خوشمزه")
        ),
        "Your host asks: \"Are you hungry?\"",
        listOf(
            StoryChoice("Yes, I'm hungry.", "بله، گرسنمه.", true),
            StoryChoice("Cloud green run.", "ابر سبز دویدن.", false),
            StoryChoice("Table Tuesday jump.", "میز سه‌شنبه پریدن.", false)
        )
    ),
    Topic(
        9, "مسیر و جهت",
        listOf(
            WordItem("Turn left", "به چپ بپیچ"),
            WordItem("Turn right", "به راست بپیچ"),
            WordItem("Go straight", "مستقیم برو"),
            WordItem("Where is...?", "... کجاست؟"),
            WordItem("Near / Far", "نزدیک / دور")
        ),
        "A tourist asks you: \"Where is the school?\"",
        listOf(
            StoryChoice("Go straight, then turn left.", "مستقیم برو، بعد به چپ بپیچ.", true),
            StoryChoice("Purple hungry five.", "بنفش گرسنه پنج.", false),
            StoryChoice("She sleep window book.", "او خواب پنجره کتاب.", false)
        )
    ),
    Topic(
        10, "خرید",
        listOf(
            WordItem("How much is it?", "قیمتش چنده؟"),
            WordItem("I want to buy...", "می‌خوام ... بخرم"),
            WordItem("Cheap / Expensive", "ارزان / گران"),
            WordItem("Money", "پول"),
            WordItem("Can I have this?", "می‌تونم این رو داشته باشم؟")
        ),
        "The shopkeeper asks: \"How can I help you?\"",
        listOf(
            StoryChoice("How much is this?", "این چنده؟", true),
            StoryChoice("Elephant seven blue.", "فیل هفت آبی.", false),
            StoryChoice("Yesterday run window.", "دیروز دویدن پنجره.", false)
        )
    ),
    Topic(
        11, "شغل‌ها",
        listOf(
            WordItem("What is your job?", "شغلت چیه؟"),
            WordItem("I am a programmer", "من برنامه‌نویسم"),
            WordItem("Teacher", "معلم"),
            WordItem("Doctor", "دکتر"),
            WordItem("Engineer", "مهندس")
        ),
        "Someone asks: \"What is your job?\"",
        listOf(
            StoryChoice("I am a student.", "من دانش‌آموزم.", true),
            StoryChoice("Cloud run seven.", "ابر دویدن هفت.", false),
            StoryChoice("Table purple doctor five.", "میز بنفش دکتر پنج.", false)
        )
    ),
    Topic(
        12, "احساسات و زمان",
        listOf(
            WordItem("I am happy", "خوشحالم"),
            WordItem("I am tired", "خسته‌ام"),
            WordItem("Today / Tomorrow / Yesterday", "امروز / فردا / دیروز"),
            WordItem("Now", "الان"),
            WordItem("Later", "بعداً")
        ),
        "A friend asks: \"How do you feel today?\"",
        listOf(
            StoryChoice("I am happy today.", "امروز خوشحالم.", true),
            StoryChoice("Bread window seven.", "نان پنجره هفت.", false),
            StoryChoice("Doctor purple sleep.", "دکتر بنفش خواب.", false)
        )
    ),
    Topic(
        13, "دعوت کردن",
        listOf(
            WordItem("Would you like to...?", "دوست داری ...؟"),
            WordItem("Let's go", "بریم"),
            WordItem("Are you free?", "وقت داری؟"),
            WordItem("Sure, why not", "حتماً چرا که نه"),
            WordItem("Maybe next time", "شاید دفعه بعد")
        ),
        "A friend asks: \"Would you like to go to the park?\"",
        listOf(
            StoryChoice("Sure, let's go!", "حتماً، بریم!", true),
            StoryChoice("Elephant cheap five.", "فیل ارزان پنج.", false),
            StoryChoice("Doctor bread Tuesday.", "دکتر نان سه‌شنبه.", false)
        )
    ),
    Topic(
        14, "روزمره خانواده",
        listOf(
            WordItem("My family", "خانواده من"),
            WordItem("Father / Mother", "پدر / مادر"),
            WordItem("Brother / Sister", "برادر / خواهر"),
            WordItem("We eat dinner together", "با هم شام می‌خوریم"),
            WordItem("We watch TV", "تلویزیون تماشا می‌کنیم")
        ),
        "A friend asks: \"What does your family do in the evening?\"",
        listOf(
            StoryChoice("We eat dinner together.", "با هم شام می‌خوریم.", true),
            StoryChoice("Cloud engineer five.", "ابر مهندس پنج.", false),
            StoryChoice("Window bread jump.", "پنجره نان پریدن.", false)
        )
    ),
    Topic(
        15, "سلامتی و احساسات",
        listOf(
            WordItem("I feel sick", "حالم بد است"),
            WordItem("I have a headache", "سردرد دارم"),
            WordItem("I feel better", "بهتر شدم"),
            WordItem("Rest", "استراحت"),
            WordItem("Take care", "مراقب خودت باش")
        ),
        "A friend notices you look tired and asks: \"Are you okay?\"",
        listOf(
            StoryChoice("I feel sick.", "حالم بد است.", true),
            StoryChoice("Purple engineer seven.", "بنفش مهندس هفت.", false),
            StoryChoice("Tomorrow bread jump.", "فردا نان پریدن.", false)
        )
    ),
    Topic(
        16, "برنامه‌های آینده",
        listOf(
            WordItem("I will study", "درس خواهم خواند"),
            WordItem("Next week", "هفته آینده"),
            WordItem("I am going to...", "قراره ..."),
            WordItem("Plan", "برنامه"),
            WordItem("Someday", "یه روزی")
        ),
        "A friend asks: \"What are your plans for next week?\"",
        listOf(
            StoryChoice("I am going to study.", "قراره درس بخونم.", true),
            StoryChoice("Cloud doctor five window.", "ابر دکتر پنج پنجره.", false),
            StoryChoice("Sick bread jump.", "بیمار نان پریدن.", false)
        )
    ),
    Topic(
        17, "آب و هوا (پیشرفته)",
        listOf(
            WordItem("It might rain", "ممکنه بارون بیاد"),
            WordItem("Cloudy", "ابری"),
            WordItem("Windy", "بادی"),
            WordItem("Season", "فصل"),
            WordItem("Temperature", "دما")
        ),
        "You look at the sky and say to your friend...",
        listOf(
            StoryChoice("It might rain today.", "ممکنه امروز بارون بیاد.", true),
            StoryChoice("Doctor seven jump plan.", "دکتر هفت پریدن برنامه.", false),
            StoryChoice("Sick window cheap.", "بیمار پنجره ارزان.", false)
        )
    ),
    Topic(
        18, "رستوران",
        listOf(
            WordItem("Table for two, please", "میز برای دو نفر لطفاً"),
            WordItem("Can I see the menu?", "می‌تونم منو رو ببینم؟"),
            WordItem("I would like...", "من ... میل دارم"),
            WordItem("The bill, please", "صورتحساب لطفاً"),
            WordItem("It was delicious", "خیلی خوشمزه بود")
        ),
        "The waiter asks: \"What would you like to order?\"",
        listOf(
            StoryChoice("I would like some bread.", "من مقداری نان میل دارم.", true),
            StoryChoice("Cloud five plan doctor.", "ابر پنج برنامه دکتر.", false),
            StoryChoice("Windy sick table.", "بادی بیمار میز.", false)
        )
    ),
    Topic(
        19, "خرید و لباس",
        listOf(
            WordItem("What size is this?", "این چه سایزیه؟"),
            WordItem("Can I try it on?", "می‌تونم امتحانش کنم؟"),
            WordItem("Shirt / Pants / Shoes", "پیراهن / شلوار / کفش"),
            WordItem("It fits well", "خوب اندازه‌ست"),
            WordItem("Color", "رنگ")
        ),
        "The shop assistant asks: \"Would you like to try it on?\"",
        listOf(
            StoryChoice("Yes, can I try it on?", "بله، می‌تونم امتحانش کنم؟", true),
            StoryChoice("Bill five cloudy.", "صورتحساب پنج ابری.", false),
            StoryChoice("Season doctor rain.", "فصل دکتر بارون.", false)
        )
    ),
    Topic(
        20, "مرور کلی",
        listOf(
            WordItem("Review", "مرور"),
            WordItem("Practice makes perfect", "تمرین باعث کمال می‌شود"),
            WordItem("I am learning English", "دارم انگلیسی یاد می‌گیرم"),
            WordItem("Well done!", "آفرین!"),
            WordItem("Keep going", "ادامه بده")
        ),
        "A friend asks: \"How is your English going?\"",
        listOf(
            StoryChoice("I am learning English.", "دارم انگلیسی یاد می‌گیرم.", true),
            StoryChoice("Fits shirt cloudy.", "اندازه پیراهن ابری.", false),
            StoryChoice("Bill season practice.", "صورتحساب فصل تمرین.", false)
        )
    )
)
