package com.example.data

data class AppealTemplate(
    val titleAr: String,
    val descriptionAr: String,
    val englishSubject: String,
    val englishMessage: String,
    val arabicTranslation: String
)

data class IssueDetail(
    val titleAr: String,
    val type: String, // "temporary", "permanent", "phone"
    val symptomsAr: String,
    val rootCauseAr: String,
    val solutionStepsAr: List<String>,
    val templates: List<AppealTemplate> = emptyList()
)

data class PlatformInfo(
    val id: String,
    val nameAr: String,
    val iconName: String, // "telegram", "whatsapp", "instagram", "facebook", "tiktok"
    val supportEmail: String,
    val descriptionAr: String,
    val badgeAr: String,
    val issues: List<IssueDetail>,
    val securityTipsAr: List<String>
)

data class SecurityGuide(
    val id: String,
    val titleAr: String,
    val iconName: String,
    val priorityAr: String, // "high", "medium", "critical"
    val overviewAr: String,
    val stepsAr: List<String>
)

data class PrivacyTip(
    val id: Int,
    val titleAr: String,
    val contentAr: String,
    val categoryAr: String
)

object PlatformDatabase {

    val tips = listOf(
        PrivacyTip(
            1,
            "تجنب تطبيقات الطرف الثالث المعدلة",
            "استخدام نسخ غير رسمية مثل (واتساب الذهبي، تليجرام المعدل) يؤدي فوراً لحظر رقمك دائمًا بسبب انتهاك التشفير وحماية البيانات.",
            "مهم جداً"
        ),
        PrivacyTip(
            2,
            "التحقق بخطوتين (2FA)",
            "تفعيل التحقق الثنائي يحميك بنسبة 99% من الاختراق وبلاغات الرشق الكيدية التي تجعل الدعم يحظر حسابك كإجراء احترازي.",
            "حماية قصوى"
        ),
        PrivacyTip(
            3,
            "حملات الإبلاغات الكيدية",
            "إذا تعرض حسابك لحملة إبلاغات مكثفة، لا تقم بتعديل اسم المستخدم أو الصورة فوراً. بدلاً من ذلك، حوّل الحساب إلى خصوصية عالية لتفادي حظر الروبوتات التلقائي.",
            "مقاومة البلاغات"
        ),
        PrivacyTip(
            4,
            "روابط المساعدة المزيفة",
            "الدعم الفني للمنصات لا يراسلك أبداً عبر الخاص ليطلب كود التحقق. كل مراسلات الدعم تتم عبر البريد الإلكتروني الرسمي للمنصة.",
            "أمان رقمي"
        ),
        PrivacyTip(
            5,
            "تحديث معلومات الاسترجاع",
            "قم بربط الحساب برقم هاتف نشط برمز دولة صحيح، وبريد إلكتروني موثوق ومفتاح أمان احتياطي دائم لسهولة مناقشة الحظر.",
            "الاسترداد"
        )
    )

    val securityGuides = listOf(
        SecurityGuide(
            "fa2",
            "تأمين الحسابات بالتحقق الثنائي والرموز الاحتياطية",
            "security",
            "CRITICAL",
            "التحقق بخطوتين هو جدار الحماية الأساسي الذي يمنع المخترقين من السيطرة على حسابك حتى لو حصلوا على كلمة المرور الأساسية.",
            listOf(
                "ادخل إلى الإعدادات الخاصة بالحساب -> الأمان والخصوصية.",
                "اختر 'التحقق بخطوتين' أو 'المصادقة الثنائية' (Two-Factor Authentication).",
                "يفضل استخدام تطبيقات المصادقة مثل (Google Authenticator) بدلاً من الرسائل النصية القصيرة لتجنب ثغرات استنساخ الشريحة (SIM Swap).",
                "احفظ الرموز الاحتياطية (Backup Codes) الـ 8 في ورقة خارجية آمنة، حيث ستنقذك لفك القفل التلقائي إذا فقدت الوصول لهاتفك."
            )
        ),
        SecurityGuide(
            "spam",
            "مواجهة وتجنب حملات البلاغات الكيدية (Mass Reporting)",
            "shield",
            "HIGH",
            "تستغل المجموعات التخريبية ثغرات البلاغات الجماعية الآلية لخداع الخوارزميات وإظهار حسابك كمنتهك للسياسات.",
            listOf(
                "إذا أحسست بوجود هجوم بلاغات كاذبة، غيّر خصوصية حسابك فوراً من 'عام' إلى 'خاص' (Private) لتقييد وصول الحساب لغير المتابعين.",
                "قم بتعطيل ميزة تلقي الرسائل الخاصة (DM) من غير الأشخاص الذين تتابعهم لمنع إرسال صيغ ملغومة تؤدي للبلاغات التلقائية.",
                "تجنب استخدام كلمات مفتاحية حساسة في البايو أو التعليقات مثل التهديد أو التداول غير المصرح لتجنب فك خوارزمية الرادار الآلي.",
                "راسل الدعم الفني بشكل استباقي من الإبلاغ عن مشكلة لتخبرهم بوجود حملة إبلاغ كاذبة تستهدف حسابك."
            )
        ),
        SecurityGuide(
            "hack",
            "طرق كشف وتأمين الروابط الملغومة والتأكد من أمانها",
            "bug_report",
            "MEDIUM",
            "تصيد البيانات عبر الصفحات المزيفة هو الأسلوب الأكثر شيوعاً لسرقة التوكينات وحظر حسابك بسبب نشر محتوى مريب بعد السيطرة عليه.",
            listOf(
                "لا تنقر أبداً على أي رابط ينتهي بنطاقات غريبة وتأكد من أن النطاق هو النطاق الرسمي للشركة مثل 'instagram.com' وليس 'instagrarn.com' (بحرف r و n).",
                "استخدم موقع VirusTotal أو موقع URLVoid لفحص وتدقيق سلامة أي رابط مشبوه قبل النقر عليه.",
                "لا تقم بتثبيت أي ملفات بصيغة APK خارجية يتم إرسالها من حسابات مجهولة تدعي أنها توفر مميزات هكر مجانية أو نسخ مدفوعة.",
                "قم بإلغاء تراخيص التطبيقات الخارجية (Apps with access) المرتبطة بحساباتك بشكل دوري."
            )
        )
    )

    val platforms = listOf(
        PlatformInfo(
            id = "telegram",
            nameAr = "تليجرام",
            iconName = "telegram",
            supportEmail = "abuse@telegram.org",
            descriptionAr = "فك قيود حسابات التليجرام، استرجاع الحسابات المحذوفة، ومراسلة منسقي السبام بذكاء.",
            badgeAr = "دعم مكافحة السبام والأمان",
            securityTipsAr = listOf(
                "فعل ميزة التحقق الثنائي ببريد إلكتروني آمن دائمًا.",
                "قم بإخفاء رقم هاتفك عن الجميع في إعدادات الخصوصية لمنع الإبلاغات برقم الهاتف.",
                "احذر من إضافتك إلى مجموعات عشوائية تروج لعملات مشبوهة."
            ),
            issues = listOf(
                IssueDetail(
                    titleAr = "حظر إرسال الرسائل (حظر السبام مؤقتاً)",
                    type = "temporary",
                    symptomsAr = "ظهور رسالة 'يمكنك فقط إرسال الرسائل لجهات الاتصال المشتركة حالياً' عند مراسلة أشخاص جدد.",
                    rootCauseAr = "قيام أشخاص بالإبلاغ عن رسائلك، أو إرسال روابط وروابط دعائية بشكل عشوائي للمستخدمين غير المسجلين كجهات اتصال.",
                    solutionStepsAr = listOf(
                        "الحل الأفضل والأسرع هو تفعيل بوت السبام الرسمي داخل تليجرام للتأكد من حالة حسابك.",
                        "افتح التليجرام وابحث عن المعرف الرسمي: @spambot وانقر على Start.",
                        "سيوضح لك البوت تاريخ وتوقيت فك الحظر الآلي بالتفصيل.",
                        "إذا كان الحظر مكبرًا أو جرى بالخطأ، اختر خيار 'هذا خطأ' للمطالبة بمراجعة بشرية سريعة.",
                        "سيطلب منك البوت كتابة شرح بسيط بالإنجليزي، يمكنك استخدام النموذج الجاهز في الأسفل."
                    ),
                    templates = listOf(
                        AppealTemplate(
                            titleAr = "صيغة فك قيود السبام بالخطأ للمنسقين",
                            descriptionAr = "استخدم هذا النموذج إذا تم تقييدك بواسطة نظام المكافحة التلقائي بالخطأ وتود استعادتها.",
                            englishSubject = "False Positive Spam Restriction on my Telegram Account",
                            englishMessage = "Dear Telegram Support, I was surprised to find that my account has been restricted from sending messages to non-mutual contacts. I am confident that I have never sent unsolicited messages or spam to anyone. My interactions are respectful and fully comply with Telegram's Terms of Service. It appears that my account was flagged by mistake by your automated filters. Please investigate and clear this restriction. Thank you.",
                            arabicTranslation = "طاقم دعم تليجرام العزيز، تفاجأت بتقييد حسابي من مراسلة الحسابات غير المشتركة. كلي ثقة أنني لم أرسل رسائل غير مرغوبة أو سبام لأحد. تعاملاتي محترمة ومتوافقة مع الشروط. يبدو أن النظام التلقائي أخطأ بفلتر حسابي. أرجو المراجعة وفك الحجز. شكراً لكم."
                        )
                    )
                ),
                IssueDetail(
                    titleAr = "حظر رقم الهاتف دائمًا (حساب محظور تمامًا)",
                    type = "permanent",
                    symptomsAr = "عند إدخال رقم هاتف للتسجيل تظهر عبارة 'هذا الرقم محظور' (This phone number is banned).",
                    rootCauseAr = "انتهاك شديد للسياسات أو تكرار الإرسال العشوائي، أو محاولة قرصنة، أو إبلاغات مكثفة عن إساءة الاستخدام.",
                    solutionStepsAr = listOf(
                        "المنفذ الوحيد لاسترجاع الرقم المحظور دائمًا هو مراسلة الدعم الفني العام لتليجرام أو فريق مكافحة الانتهاكات عبر البريد الإلكتروني.",
                        "يجب مراسلة abuse@telegram.org أو recover@telegram.org باستخدام بريدك الشخصي.",
                        "يجدر بك تضمين رقم هاتفك بصيغته الدولية الكاملة (مثال: +9665xxxxxxxx).",
                        "اشرح المشكلة بأسلوب مهذب واحترافي مستعيناً بالصيغة المرفقة أدناه ليدقّق فريق العمل اليدوي في الحظر."
                    ),
                    templates = listOf(
                        AppealTemplate(
                            titleAr = "صيغة المطالبة برفع الحظر عن رقم الهاتف المحظور",
                            descriptionAr = "أقوى خطاب رسمي لمراسلة الدعم العام لفك حظر الأرقام.",
                            englishSubject = "Restoration of Banned Telegram Phone Number +[YourNumber]",
                            englishMessage = "Dear Telegram Team, My mobile number is currently showing as 'Banned' when I attempt to register or sign in. This number is my personal active line, and I have not authorized or engaged in any activity that violates Telegram security policies. If any violation occurred, it must have been a technical error or unauthorized access before I secured the line. I kindly request your team to review and lift the block on my number so I can utilize Telegram for my legitimate daily needs. Phone: +[CountryCode][Number]",
                            arabicTranslation = "فريق تليجرام العزيز، رقم هاتفي يظهر محظوراً عند البدء بالتسجيل. هذا هو رقمي الشخصي النشيط، ولم أقم بأي عمل يخالف شروط وتأمين تليجرام. إذا حدث انتهاك فمن الممكن أنه فني أو نتيجة لوصول غير مصرح به قبل شراء وتوثيق الخط. أرجو فك الحظر. الهاتف: +..."
                        )
                    )
                )
            )
        ),
        PlatformInfo(
            id = "whatsapp",
            nameAr = "واتساب",
            iconName = "whatsapp",
            supportEmail = "support@support.whatsapp.com",
            descriptionAr = "حل مشكلة الحظر المؤقت، الحظر الدائم لقم هاتفك، وكيفية إرسال التظلمات المباشرة للشركة.",
            badgeAr = "استرداد وأمان الأرقام الهاتفيّة",
            securityTipsAr = listOf(
                "لا تستخدم إطلاقاً تطبيقات واتساب المعدلة كنسخة بلس أو العنابي لأن الحظر عليها تلقائي.",
                "لا تقم بإضافة أرقام بكميات للجروبات، تجنب إرسال رسائل جماعية للغرباء.",
                "فعل خيار المصادقة الثنائية وقفل التطبيق بالبصمة لتفادي الاختراقات."
            ),
            issues = listOf(
                IssueDetail(
                    titleAr = "الحظر الدائم للرقم (رقمك محظور من استخدام واتساب)",
                    type = "permanent",
                    symptomsAr = "ظهور شاشة تخبرك بـ 'هذا الحساب محظور من استخدام واتساب بسبب استخدام السبام' أو 'تم حظر رقمك'.",
                    rootCauseAr = "إبلاغ عدد كبير من المستخدمين عن حسابك دفعة واحدة، أو عمل حملات إرسال واسعة، أو إرسال روابط غير موثوقة.",
                    solutionStepsAr = listOf(
                        "قم بإرسال رسالة بريد إلكتروني رسمية إلى support@support.whatsapp.com أو ارفع تظلم من داخل التطبيق نفسه.",
                        "إذا فتحت واتساب ستجد زراً مكتوباً عليه 'طلب مراجعة' (Request Review)، انقر عليه لتكتب سبب تظلمك.",
                        "اكتب تظلمك بالإنجليزية مستعيناً بالنموذج المرفق لتسريع الفحص من الدعم الفني.",
                        "عادة ما تستغرق المراجعة اليدوية من 6 إلى 24 ساعة، وسيصلك إشعار بالنتيجة."
                    ),
                    templates = listOf(
                        AppealTemplate(
                            titleAr = "صيغة طلب رفع حظر واتساب دائم لتظلم حقيقي",
                            descriptionAr = "تظلم احترافي باللغة الإنجليزية يثبت نيتك الطيبة ويطالب باستعادة رقمك.",
                            englishSubject = "Urgent Appeal: Banned WhatsApp Account Restoration (+[PhoneNumber])",
                            englishMessage = "To the Technical Support Team at WhatsApp, I am writing to appeal the suspension of my WhatsApp account linked to the telephone number: +[CountryCode][Number]. My account was suddenly deactivated without any prior warnings. I rely on WhatsApp everyday for crucial personal and business communication. I deeply clean and follow the Terms of Use, and guarantee no intentional violations. Please re-examine this ban manually as I assume my actions were falsely interpreted by automated systems. Kindly unlock my account promptly. Best regards.",
                            arabicTranslation = "إلى طاقم دعم واتساب للتقنيات، أكتب اليوم لطلب فك حظر حسابي المرتبط بالهاتف: ... تم تعطيله فجأة بلا سابق إنذار. أعتمد على واتساب للتواصل الأساسي اليومي والعمل. ألتزم تاماً بالقوانين وأضمن عدم ارتكاب مخالفات متعمدة. أرجو مرونة المراجعة اليدوية وفك حظر حسابي سريعاً. مع خالص الاحترام."
                        )
                    )
                ),
                IssueDetail(
                    titleAr = "الحظر المؤقت المتكرر (مؤقت بالساعات)",
                    type = "temporary",
                    symptomsAr = "ظهور تيمر (مؤقت تنازلي) يمنعك من الدردشة لمدد تتراوح بين ساعة إلى 48 ساعة.",
                    rootCauseAr = "استخدام نسخ غير معتمدة من التطبيق مثل GBWhatsApp أو نسخ بلس، أو نقل الشات بشكل غير سليم.",
                    solutionStepsAr = listOf(
                        "الحل الفوري هو التوقف الفوري عن استخدام التطبيق المعدل لكي لا يتحول الحظر إلى دائم.",
                        "قم بعمل نسخة احتياطية من شاتك (إذا كان التطبيق المعدل يسمح بذلك).",
                        "احذف التطبيق المعدل بالكامل من جهازك.",
                        "قم بتحميل واتساب الرسمي من متجر Google Play وسجل دخولك بشكل طبيعي وسيعود بريق حسابك بعد انتهاء عداد الوقت."
                    ),
                    templates = emptyList()
                )
            )
        ),
        PlatformInfo(
            id = "instagram",
            nameAr = "إنستغرام",
            iconName = "instagram",
            supportEmail = "support@instagram.com",
            descriptionAr = "إصلاح مشاكل تعطيل الحسابات الاحترازية، التخلص من حظر المتابعة واللايكات المؤقت، والطعن بالهوية.",
            badgeAr = "استرجاع الصورة والصفحات الشخصية",
            securityTipsAr = listOf(
                "احذر من البرامج التي تعد بزيادة المتابعين لأنها تسحب التوكن وتعرضك للإغلاق الفوري.",
                "لا تقم بنشر صور عليها حقوق ملكية فكرية أو تقع تحت إطار المضايقات البصرية.",
                "تأكد من تأكيد رقم هاتفك والايميل لتجاوز الفحص الأمني."
            ),
            issues = listOf(
                IssueDetail(
                    titleAr = "الحظر الاحترازي والتعطيل النهائي (حساب معطل)",
                    type = "permanent",
                    symptomsAr = "ظهور شاشة 'My Account Has Been Disabled' أو 'تم إلغاء تنشيط حسابك لعدم اتباع الإرشادات'.",
                    rootCauseAr = "بلاغات جماعية من منافسين، أو نشر صور تعتبرها الخوارزمية مخالفة للحقوق الفكرية أو الآدابالعامة.",
                    solutionStepsAr = listOf(
                        "افتح تطبيق إنستقرام وحاول تسجيل الدخول، ستظهر لك لوحة تبلغك بالتعطيل مع رابط لمراسلة الدعم أو طلب الاعتراض.",
                        "إذا لم يظهر، انتقل لمركز مساعدة إنستقرام وادخل على نموذج 'الإبلاغ عن حساب معطل بالخطأ' (My Account has been deactivated).",
                        "املأ الحقول بدرجة عالية من الدقة: الاسم بالكامل، اسم المستخدم الخالي من الأخطاء، والبريد الإلكتروني المربوط بالحساب.",
                        "استخدم الصيغة المرفقة بالأسفل لتقديم الطعن، وانتظر رد الدعم، حيث قد يطلبون منك التقاط سيلفي تحمل ورقة بها كود التوثيق يدوياً."
                    ),
                    templates = listOf(
                        AppealTemplate(
                            titleAr = "صيغة فك الحظر الاحترازي لإنستقرام",
                            descriptionAr = "خطاب رسمي يُعاد فيه طلب التأكيد على عدم انتهاك القواعد.",
                            englishSubject = "A disabled Instagram Account Appeal Request - [@YourUsername]",
                            englishMessage = "Dear Instagram Team, My personal Instagram handle [@YourUsername] is disabled. I was informed that it violated Community Guidelines, but I strongly assure you that I am an educational content creator and I do not violate Instagram rules. I respect the community, privacy, and safety regulations. My account has memories and business connections, and this decision is harming me. Please manually review my media feed and reactive it. Thank you.",
                            arabicTranslation = "طاقم إنستقرام العزيز، معرفي الشخصي ... تعرض للإيقاف بشكل مفاجئ. لقد أُبلغت بمخالفة الإرشادات ولكن أؤكد لكم أنني صانع محتوى تعليمي ولا أخالف سياسات المنصة. حسابي يضم ذكرياتي وعلاقات عمل وهذا يضرني بشدة. أرجو المراجعة اليدوية للمنشورات وإعادة تفعيله. مع الشكر."
                        )
                    )
                ),
                IssueDetail(
                    titleAr = "حظر المهام والتفاعل المؤقت (Action Blocked)",
                    type = "temporary",
                    symptomsAr = "عدم القدرة على عمل لايك أو متابعة أو كتابة تعليقات مع ظهور نافذة تقول 'يحظر تنفيذ هذا الإجراء'.",
                    rootCauseAr = "استخدام أدوات آلية أو الرغبة في زيادة المتابعين السريعة عبر القيام بآلاف اللايكات في ثوانٍ.",
                    solutionStepsAr = listOf(
                        "توقف تامًا عن ضغط زر المتابعة أو اللايك لمدة 24 إلى 48 ساعة دون محاولة تكرار المحاولة.",
                        "سجل الخروج من تطبيق إنستقرام، ثم قم بمسح التخزين المؤقت (Clear Cache) للتطبيق بالكامل.",
                        "افتح تطبيق إنستقرام من جديد وسجل دخولك، وراقب فك الحظر بلطف هادئ."
                    ),
                    templates = emptyList()
                )
            )
        ),
        PlatformInfo(
            id = "facebook",
            nameAr = "فيسبوك",
            iconName = "facebook",
            supportEmail = "appeals@fb.com",
            descriptionAr = "إصلاح قفل الحساب الأمني الذاتي واستعادة الحسابات الملغية التي رُفض طعنها الأولي.",
            badgeAr = "التحقق وتخطي الأقفال الأمنية",
            securityTipsAr = listOf(
                "استعمل اسمك الحقيقي وتاريخ ميلادك الحقيقي المطابق للهوية الوطنية لكي تسترجع حسابك دائمًا.",
                "لا تقم بنشر تعليقات متكررة بنفس النص في صفحات ومجموعات مختلفة لكي لا تصنف كسبام صريح.",
                "فعل الحماية العشائرية للحساب عبر اختيار الأصدقاء الموثوقين لدود البلاغات."
            ),
            issues = listOf(
                IssueDetail(
                    titleAr = "الحساب معطل أمنيًا أو تم الاحتفاظ بملف الشخصية",
                    type = "permanent",
                    symptomsAr = "ظهور تذكير يفيد 'تم تعطيل حسابك على فيسبوك' ولا يمكن الدخول إلى المخطط الزمني.",
                    rootCauseAr = "فشل في تأكيد الهوية، أو سلوك عشوائي، أو محاولات متعددة لتغيير كلمة المرور من مواقع متباعدة.",
                    solutionStepsAr = listOf(
                        "الحل الأمثل في فيسبوك هو تقديم نموذج تأكيد الهوية بواسطة بطاقة شخصية صادرة عن جهة رسمية (هوية / رخصة قيادة / جواز سفر).",
                        "توجه إلى رابط 'تأكيد هويتك باستخدام فيسبوك' في المتصفح.",
                        "التقط صورة واضحة جداً للهوية بظروف إضاءة جيدة بدون فلاش يخفي تفاصيلها.",
                        "قم برفع الصورة، واستعن بخطاب الدعم الفني بالإنجليزية الموفر أدناه.",
                        "ستنتظر قرار مركز المراجعات والذي يتراوح من 3 أيام إلى أسبوع عمل."
                    ),
                    templates = listOf(
                        AppealTemplate(
                            titleAr = "صيغة فك حظر حسابات فيسبوك الموقوفة وتأكيد الهوية",
                            descriptionAr = "رسالة تقنية مرفقة بالطعن لتوضيح هويتك الشخصية ونقاء حسابك.",
                            englishSubject = "Re-examination of Disabled Personal Profile on Facebook",
                            englishMessage = "Dear Facebook Support Administration, My personal Facebook profile has been disabled for reasons that remain unclear. I want to confirm that I only use my real legal name and details matching my official identity card. I am a long-time member of the platform, and I deeply value and respect the Community Standards. This profile is my main bridge to my direct family. Please review my submitted government ID scan and reinstate my privileges. Respectfully.",
                            arabicTranslation = "إدارة دعم فيسبوك العزيزة، حسابي الشخصي تم تعطيله لأسباب غير جلية. أود التأكيد أنني أستخدم اسمي القانوني الحقيقي وتفاصيلي المطابقة لبطاقة هويتي الرسمية. أنا عضو قديم وأحترم تمامًا معايير المجتمع. هذا الحساب هو جسري الأساسي للتواصل مع عائلتي. أرجو تدقيق الهوية وإعادة تفعيل الحساب."
                        )
                    )
                )
            )
        ),
        PlatformInfo(
            id = "tiktok",
            nameAr = "تيك توك",
            iconName = "tiktok",
            supportEmail = "feedback@tiktok.com",
            descriptionAr = "حلول حظر العمر المفاجئ، سحب طعونات انتهاك معايير المجتمع لمقاطع الفيديو المستهدفة.",
            badgeAr = "أمان الفيديوهات والقنوات الإبداعية",
            securityTipsAr = listOf(
                "تجنب نشر أو إعادة مشاركة مقاطع فيديو مأخوذة من منصات أخرى تحمل علامة مائية لئلا تتهم بالسرقة المنتظمة.",
                "قم بملء السن الحقيقي بطريقة واضحة لمنع الحظر المتعلق بالعمر.",
                "امسح ذاكرة التخزين المؤقت باستمرار لتجنب خلل الخوارزميات."
            ),
            issues = listOf(
                IssueDetail(
                    titleAr = "تعليق الحساب نهائيًا بسبب انتهاك إرشادات المجتمع",
                    type = "permanent",
                    symptomsAr = "رسالة 'تم حظر حسابك نهائياً' عند محاولة تصفح واجهتك الرقمية الرئيسية.",
                    rootCauseAr = "تراكم الإنذارات على المقاطع المنشورة، أو بلاغات جماعية منسّقة عن مخالفة قوانين النشر والألفاظ.",
                    solutionStepsAr = listOf(
                        "يمكنك المراسلة عبر البريد الإلكتروني المباشر لفريق التظلمات أو رفع طعن من داخل شاشة الحجز في التطبيق.",
                        "أرسل بريداً إلى: feedback@tiktok.com أو community@tiktok.com.",
                        "أرفق اسم حسابك المسبوق برمز @ (مثال: @user_name).",
                        "اكتب رسالة تقنية دقيقة لحوار الدعم وطلب المراجعة البشرية للمقاطع من المختصين وفقاً للصيغة المرفقة."
                    ),
                    templates = listOf(
                        AppealTemplate(
                            titleAr = "صيغة استرداد قناة تيك توك محظورة بالخطأ",
                            descriptionAr = "تظلم موجه لمكتب جودة محتوى تيك توك ومراجعي الشكاوي.",
                            englishSubject = "Appeal Request for Banned TikTok Account - [@YourUsername]",
                            englishMessage = "Hi TikTok Administration, I am contacting you to appeal the permanent suspension of my account [@YourUsername]. I received an alert stating it was banned due to community guidelines. I sincerely think this is an automated filtering issue. I work hard to craft educational, engaging, and completely safe footage that follows all regulations. I appreciate TikTok's effort in keeping the stream safe, but please re-evaluate my overall content files manually. I look forward to your positive feedback.",
                            arabicTranslation = "مرحباً إدارة تيك توك، أتواصل معكم لتقديم طلب تظلم ضد الحظر الدائم لحسابي ... لقد تلقيت تنبيهاً بالإيقاف بسبب الإرشادات. كلي قناعة أن هذا فلترة آلية خاطئة. أعمل بجد لصنع مقاطع تعليمية وتثقيفية آمنة كلياً وممتثلة للشروط. أقدر عملكم الشاق لحماية مجتمع تيك توك وأرجو مراجعة محتوى حسابي يدوياً بالكامل. شاكر لكم تفهمكم."
                        )
                    )
                )
            )
        )
    )
}
