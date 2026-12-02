public class QuestionBank {
    private Question[] questions;

    public QuestionBank() {
        this.questions = new Question[60];
    }

    public void loadQuestions() {
        this.questions[0] = new Question("What is the only part of the body where dogs have functional sweat glands to regulate their temperature?", "Dogs", new Answer[] {
                new Answer('A', "On their tongue and snout", false),
                new Answer('B', "On the pads of their paws", true),
                new Answer('C', "Behind their ears", false)
        });

        this.questions[1] = new Question("What range of colors can dogs primarily perceive due to their dichromatic vision?", "Dogs", new Answer[] {
                new Answer('A', "Shades of blue and yellow", true),
                new Answer('B', "Shades of red and green", false),
                new Answer('C', "Only grayscale", false)
        });

        this.questions[2] = new Question("Which compound found in chocolate is highly toxic to dogs?", "Dogs", new Answer[] {
                new Answer('A', "Lactose", false),
                new Answer('B', "Fructose", false),
                new Answer('C', "Theobromine", true)
        });

        this.questions[3] = new Question("How many permanent teeth does a healthy adult dog have in total?", "Dogs", new Answer[] {
                new Answer('A', "32 teeth", false),
                new Answer('B', "42 teeth", true),
                new Answer('C', "48 teeth", false)
        });

        this.questions[4] = new Question("Which dog breed is known for not barking conventionally and instead making a sound similar to yodeling?", "Dogs", new Answer[] {
                new Answer('A', "Basenji", true),
                new Answer('B', "Shiba Inu", false),
                new Answer('C', "Whippet", false)
        });

        this.questions[5] = new Question("What is the normal resting body temperature of an adult dog?", "Dogs", new Answer[] {
                new Answer('A', "Between 36.0 °C and 37.2 °C", false),
                new Answer('B', "Between 38.0 °C and 39.2 °C", true),
                new Answer('C', "Between 40.0 °C and 41.0 °C", false)
        });

        this.questions[6] = new Question("What is the function of the vomeronasal organ (or Jacobson's organ) located in the roof of a dog's mouth?", "Dogs", new Answer[] {
                new Answer('A', "Regulating saliva production during digestion", false),
                new Answer('B', "Detecting pheromones and chemical signals", true),
                new Answer('C', "Balancing internal ear pressure", false)
        });

        this.questions[7] = new Question("What physical trait distinguishes the Chow Chow and the Shar Pei from the vast majority of other dog breeds?", "Dogs", new Answer[] {
                new Answer('A', "They lack retractable claws on their hind legs", false),
                new Answer('B', "They have a blue-black tongue", true),
                new Answer('C', "They possess a double row of incisor teeth", false)
        });

        this.questions[8] = new Question("What was the name of the Soviet stray dog that became the first living creature to orbit the Earth in 1957?", "Dogs", new Answer[] {
                new Answer('A', "Belka", false),
                new Answer('B', "Strelka", false),
                new Answer('C', "Laika", true)
        });

        this.questions[9] = new Question("Which eye structure allows dogs to see much better than humans in low-light conditions?", "Dogs", new Answer[] {
                new Answer('A', "The tapetum lucidum", true),
                new Answer('B', "The fovea centralis", false),
                new Answer('C', "The ciliary body", false)
        });

        this.questions[10] = new Question("Approximately how long is a female dog's gestation period?", "Dogs", new Answer[] {
                new Answer('A', "About 45 days", false),
                new Answer('B', "About 63 days", true),
                new Answer('C', "About 90 days", false)
        });

        this.questions[11] = new Question("What does a dog's yawn generally indicate when it is not sleepy and hasn't just woken up?", "Dogs", new Answer[] {
                new Answer('A', "A calming signal in response to stress or discomfort", true),
                new Answer('B', "A direct invitation to play or run", false),
                new Answer('C', "A lack of oxygen due to overheating", false)
        });

        this.questions[12] = new Question("Which breed is recognized as the fastest in the world, capable of reaching speeds of around 72 km/h (45 mph)?", "Dogs", new Answer[] {
                new Answer('A', "Greyhound", true),
                new Answer('B', "Weimaraner", false),
                new Answer('C', "Doberman Pinscher", false)
        });

        this.questions[13] = new Question("What unique physical feature on every dog is equivalent to a human fingerprint?", "Dogs", new Answer[] {
                new Answer('A', "The pattern of spots on the roof of their mouth", false),
                new Answer('B', "The pattern of ridges and creases on their nose", true),
                new Answer('C', "The exact shape of the folds in their ears", false)
        });

        this.questions[14] = new Question("Which giant breed originating in Switzerland is historically famous for rescuing people lost in the snow of the Alps?", "Dogs", new Answer[] {
                new Answer('A', "Newfoundland", false),
                new Answer('B', "Saint Bernard", true),
                new Answer('C', "Great Dane", false)
        });

        this.questions[15] = new Question("Why are puppies born with their eyes and ear canals completely closed?", "Dogs", new Answer[] {
                new Answer('A', "To prevent infections from amniotic fluid during birth", false),
                new Answer('B', "Because their nervous system is still immature and finishes developing after birth", true),
                new Answer('C', "Because their skull does not yet have room to house the eyeballs", false)
        });

        this.questions[16] = new Question("Which Mexican dog breed is almost completely hairless due to a dominant genetic mutation?", "Dogs", new Answer[] {
                new Answer('A', "Chihuahua", false),
                new Answer('B', "Xoloitzcuintli", true),
                new Answer('C', "Rhodesian Ridgeback", false)
        });

        this.questions[17] = new Question("What function do the vibrissae (whiskers) located on a dog's muzzle and above its eyes serve?", "Dogs", new Answer[] {
                new Answer('A', "Protecting the skin from sunburn", false),
                new Answer('B', "Acting as tactile sensors that detect air currents and nearby objects", true),
                new Answer('C', "Filtering out dust before it enters the nostrils", false)
        });

        this.questions[18] = new Question("From which wild species are all modern domestic dogs directly descended?", "Dogs", new Answer[] {
                new Answer('A', "The Eurasian golden jackal", false),
                new Answer('B', "An extinct population of gray wolf", true),
                new Answer('C', "The common red fox", false)
        });

        this.questions[19] = new Question("Why do dogs often walk in circles before lying down to sleep?", "Dogs", new Answer[] {
                new Answer('A', "To stimulate blood circulation in their paws", false),
                new Answer('B', "It is an inherited instinct to flatten grass and check for potential dangers", true),
                new Answer('C', "To align their body with the Earth's magnetic field", false)
        });

        this.questions[20] = new Question("What taste sensation are cats unable to detect due to a genetic mutation in their taste receptors?", "Cats", new Answer[] {
                new Answer('A', "Bitterness", false),
                new Answer('B', "Sweetness", true),
                new Answer('C', "Saltiness", false)
        });

        this.questions[21] = new Question("How many toes does a typical domestic cat have in total across all four paws?", "Cats", new Answer[] {
                new Answer('A', "16 toes", false),
                new Answer('B', "18 toes", true),
                new Answer('C', "20 toes", false)
        });

        this.questions[22] = new Question("What is the scientific term for a group of cats?", "Cats", new Answer[] {
                new Answer('A', "A pack", false),
                new Answer('B', "A parliament", false),
                new Answer('C', "A clowder", true)
        });

        this.questions[23] = new Question("Which anatomical feature allows cats to squeeze through any opening their head can fit into?", "Cats", new Answer[] {
                new Answer('A', "Their free-floating collarbones (clavicles)", true),
                new Answer('B', "Their hollow leg bones", false),
                new Answer('C', "Their lack of a sternum", false)
        });

        this.questions[24] = new Question("How many permanent teeth does an adult domestic cat have?", "Cats", new Answer[] {
                new Answer('A', "26 teeth", false),
                new Answer('B', "30 teeth", true),
                new Answer('C', "36 teeth", false)
        });

        this.questions[25] = new Question("Which cat breed is naturally tailless due to a spontaneous genetic mutation originating on an island in the Irish Sea?", "Cats", new Answer[] {
                new Answer('A', "Scottish Fold", false),
                new Answer('B', "Abyssinian", false),
                new Answer('C', "Manx", true)
        });

        this.questions[26] = new Question("What is the primary purpose of a cat's slow blink directed at a human or another cat?", "Cats", new Answer[] {
                new Answer('A', "Clearing dust from the cornea", false),
                new Answer('B', "Communicating trust, affection, and non-aggression", true),
                new Answer('C', "Adjusting pupil dilation to bright light", false)
        });

        this.questions[27] = new Question("Approximately what percentage of their lives do domestic cats spend sleeping?", "Cats", new Answer[] {
                new Answer('A', "About 40%", false),
                new Answer('B', "About 50%", false),
                new Answer('C', "About 70%", true)
        });

        this.questions[28] = new Question("What is the name of the first cat launched into space by France in 1963?", "Cats", new Answer[] {
                new Answer('A', "Félicette", true),
                new Answer('B', "Belka", false),
                new Answer('C', "Minette", false)
        });

        this.questions[29] = new Question("What are the backward-facing spines on a cat's tongue called that help with grooming and stripping meat from bones?", "Cats", new Answer[] {
                new Answer('A', "Villi", false),
                new Answer('B', "Papillae", true),
                new Answer('C', "Cilia", false)
        });

        this.questions[30] = new Question("Which common household flower is fatally toxic to cats, even in tiny amounts like pollen or vase water?", "Cats", new Answer[] {
                new Answer('A', "Roses", false),
                new Answer('B', "Orchids", false),
                new Answer('C', "Lilies", true)
        });

        this.questions[31] = new Question("What is a cat's normal resting heart rate in beats per minute?", "Cats", new Answer[] {
                new Answer('A', "60 to 90 bpm", false),
                new Answer('B', "140 to 220 bpm", true),
                new Answer('C', "250 to 300 bpm", false)
        });

        this.questions[32] = new Question("Why do adult domestic cats typically meow at humans, whereas they rarely meow at other adult cats?", "Cats", new Answer[] {
                new Answer('A', "They learned it is an effective way to get human attention and resources", true),
                new Answer('B', "Their vocal cords only develop fully around humans", false),
                new Answer('C', "Other cats cannot hear the frequency of a meow", false)
        });

        this.questions[33] = new Question("Which wild feline species is the direct ancestor of the modern domestic cat?", "Cats", new Answer[] {
                new Answer('A', "The Eurasian lynx", false),
                new Answer('B', "The ocelot", false),
                new Answer('C', "The African wildcat (Felis lybica)", true)
        });

        this.questions[34] = new Question("What is the name of the reflex that allows a falling cat to twist its body and land on its feet?", "Cats", new Answer[] {
                new Answer('A', "The righting reflex", true),
                new Answer('B', "The Moro reflex", false),
                new Answer('C', "The vestibulo-ocular reflex", false)
        });

        this.questions[35] = new Question("Which ancient civilization worshipped cats as sacred animals and associated them with the goddess Bastet?", "Cats", new Answer[] {
                new Answer('A', "Ancient Rome", false),
                new Answer('B', "Ancient Egypt", true),
                new Answer('C', "Mesopotamia", false)
        });

        this.questions[36] = new Question("What is the frequency range (in Hertz) of a domestic cat's purr, which is believed to promote tissue healing?", "Cats", new Answer[] {
                new Answer('A', "5 to 15 Hz", false),
                new Answer('B', "200 to 400 Hz", false),
                new Answer('C', "25 to 150 Hz", true)
        });

        this.questions[37] = new Question("Which cat breed is known for having folded ears caused by a dominant gene affecting cartilage?", "Cats", new Answer[] {
                new Answer('A', "Scottish Fold", true),
                new Answer('B', "Maine Coon", false),
                new Answer('C', "Ragdoll", false)
        });

        this.questions[38] = new Question("What is the name of the third eyelid that moves diagonally across a cat's eye to protect and moisten it?", "Cats", new Answer[] {
                new Answer('A', "The nictitating membrane", true),
                new Answer('B', "The sclera", false),
                new Answer('C', "The conjunctiva", false)
        });

        this.questions[39] = new Question("Which cat breed holds the Guinness World Record for being the longest domestic cat breed?", "Cats", new Answer[] {
                new Answer('A', "Siamese", false),
                new Answer('B', "Sphynx", false),
                new Answer('C', "Maine Coon", true)
        });

        this.questions[40] = new Question("Which common fruit contains a compound called persin that is highly toxic to pet birds?", "Birds", new Answer[] {
                new Answer('A', "Banana", false),
                new Answer('B', "Avocado", true),
                new Answer('C', "Blueberry", false)
        });

        this.questions[41] = new Question("What is the name of the vocal organ located at the base of a bird's trachea that allows parrots to mimic human speech?", "Birds", new Answer[] {
                new Answer('A', "The larynx", false),
                new Answer('B', "The pharynx", false),
                new Answer('C', "The syrinx", true)
        });

        this.questions[42] = new Question("Which small Australian parrot is the most popular pet bird species in the world?", "Birds", new Answer[] {
                new Answer('A', "The budgerigar (budgie)", true),
                new Answer('B', "The cockatiel", false),
                new Answer('C', "The lovebird", false)
        });

        this.questions[43] = new Question("Why are non-stick cookware fumes (like overheated Teflon) fatal to pet birds?", "Birds", new Answer[] {
                new Answer('A', "The fumes instantly paralyze their digestive tract", false),
                new Answer('B', "Birds have an extremely efficient respiratory system that rapidly absorbs toxic gases", true),
                new Answer('C', "The particles coat their feathers and cause hypothermia", false)
        });

        this.questions[44] = new Question("How are a parrot's toes arranged to help them climb and grasp objects?", "Birds", new Answer[] {
                new Answer('A', "Three toes pointing forward and one pointing backward", false),
                new Answer('B', "All four toes pointing forward", false),
                new Answer('C', "Two toes pointing forward and two pointing backward (zygodactyl)", true)
        });

        this.questions[45] = new Question("What is the fleshy, waxy structure located above the beak of budgerigars and parrots that often indicates sex in budgies?", "Birds", new Answer[] {
                new Answer('A', "The cere", true),
                new Answer('B', "The wattle", false),
                new Answer('C', "The comb", false)
        });

        this.questions[46] = new Question("Which African parrot species is famous for having the cognitive ability of a human toddler and a vocabulary of hundreds of words?", "Birds", new Answer[] {
                new Answer('A', "Senegal Parrot", false),
                new Answer('B', "African Grey Parrot", true),
                new Answer('C', "Meyer's Parrot", false)
        });

        this.questions[47] = new Question("What is the primary function of a cuttlebone placed inside a pet bird's cage?", "Birds", new Answer[] {
                new Answer('A', "Acting as a sponge to absorb excess moisture in the cage", false),
                new Answer('B', "Serving as nesting material for female birds", false),
                new Answer('C', "Providing a rich source of calcium and helping keep the beak trimmed", true)
        });

        this.questions[48] = new Question("What are newly growing feathers encased in a protective keratin sheath called?", "Birds", new Answer[] {
                new Answer('A', "Pin feathers (or blood feathers)", true),
                new Answer('B', "Down feathers", false),
                new Answer('C', "Contour feathers", false)
        });

        this.questions[49] = new Question("What does it generally mean when a pet parrot grinds its beak softly before going to sleep?", "Birds", new Answer[] {
                new Answer('A', "It is experiencing severe dental pain", false),
                new Answer('B', "It feels safe, relaxed, and content", true),
                new Answer('C', "It is preparing to regurgitate food out of stress", false)
        });

        this.questions[50] = new Question("Which small crested parrot native to Australia is known for whistling tunes and having bright orange cheek patches?", "Birds", new Answer[] {
                new Answer('A', "Sun Conure", false),
                new Answer('B', "Eclectus Parrot", false),
                new Answer('C', "Cockatiel", true)
        });

        this.questions[51] = new Question("What is the name of the muscular pouch near a bird's throat used to temporarily store and soften food before digestion?", "Birds", new Answer[] {
                new Answer('A', "The crop", true),
                new Answer('B', "The gizzard", false),
                new Answer('C', "The cloaca", false)
        });

        this.questions[52] = new Question("Why should mirrors generally be avoided as toys for solitary pet birds like budgies or cockatiels?", "Birds", new Answer[] {
                new Answer('A', "Birds cannot see their own reflection due to ultraviolet vision", false),
                new Answer('B', "The bird may become obsessed with its reflection, leading to stress and behavioral issues", true),
                new Answer('C', "The glass reflects light at a frequency that damages their retinas", false)
        });

        this.questions[53] = new Question("Which parrot species exhibits extreme sexual dimorphism, where males are bright green and females are vibrant red and blue?", "Birds", new Answer[] {
                new Answer('A', "Scarlet Macaw", false),
                new Answer('B', "Blue-and-gold Macaw", false),
                new Answer('C', "Eclectus Parrot", true)
        });

        this.questions[54] = new Question("What gland located near the base of a bird's tail produces oil used during preening to waterproof feathers?", "Birds", new Answer[] {
                new Answer('A', "The uropygial gland (preen gland)", true),
                new Answer('B', "The sebaceous gland", false),
                new Answer('C', "The adrenal gland", false)
        });

        this.questions[55] = new Question("How long can large pet parrots like Macaws and Cockatoos live in captivity with proper care?", "Birds", new Answer[] {
                new Answer('A', "15 to 20 years", false),
                new Answer('B', "50 to 80 years or more", true),
                new Answer('C', "25 to 30 years", false)
        });

        this.questions[56] = new Question("Which small songbird, originally native to the Macaronesian islands, has been bred in captivity for centuries for its singing ability?", "Birds", new Answer[] {
                new Answer('A', "Zebra Finch", false),
                new Answer('B', "Java Sparrow", false),
                new Answer('C', "Domestic Canary", true)
        });

        this.questions[57] = new Question("What behavior in pet parrots involves rapid pupil dilation and contraction to express excitement, curiosity, or aggression?", "Birds", new Answer[] {
                new Answer('A', "Eye pinning", true),
                new Answer('B', "Head bobbing", false),
                new Answer('C', "Beak clicking", false)
        });

        this.questions[58] = new Question("Why is an all-seed diet considered unhealthy as the sole nutrition for most pet parrots?", "Birds", new Answer[] {
                new Answer('A', "Seeds contain natural toxins that accumulate in the liver over time", false),
                new Answer('B', "It is excessively high in fat and deficient in essential vitamins like Vitamin A and calcium", true),
                new Answer('C', "Parrots lack the digestive enzymes needed to break down seed hulls", false)
        });

        this.questions[59] = new Question("Which small, stocky African parrot species is famous for forming strong, affectionate pair bonds?", "Birds", new Answer[] {
                new Answer('A', "Lovebird (Agapornis)", true),
                new Answer('B', "Quaker Parrot", false),
                new Answer('C', "Lorikeet", false)
        });
    }

    public Question[] getRandomByCategory(String category, int amount) {

        Question[] categoryPool = new Question[20];
        int poolIndex = 0;
        for (int i = 0; i < this.questions.length; i++) {
            if (this.questions[i].getCategory().equalsIgnoreCase(category)) {
                categoryPool[poolIndex] = this.questions[i];
                poolIndex++;
            }
        }

        Question[] selectedQuestions = new Question[amount];
        int count = 0;
        while (count < amount) {
            int randomIndex = (int) (Math.random() * poolIndex);
            Question candidate = categoryPool[randomIndex];

            if (!isAlreadySelected(selectedQuestions, candidate, count)) {
                selectedQuestions[count] = candidate;
                count++;
            }
        }

        return selectedQuestions;
    }

    private boolean isAlreadySelected(Question[] selected, Question candidate, int currentCount) {
        for (int i = 0; i < currentCount; i++) {
            if (selected[i].equals(candidate)) {
                return true;
            }
        }
        return false;
    }
}