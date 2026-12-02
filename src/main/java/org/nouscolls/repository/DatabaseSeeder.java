package org.nouscolls.repository;

import org.nouscolls.model.Question;

import java.util.ArrayList;
import java.util.List;

public class DatabaseSeeder {

    public static void seedIfEmpty(DataRepository repository) {
        if (repository.countAllQuestions() > 0) {
            return;
        }

        List<Question> questions = new ArrayList<>();

        questions.add(new Question("DOGS", "EN",
                "What is the only part of the body where dogs have functional sweat glands to regulate their temperature?",
                List.of("On their tongue and snout", "On the pads of their paws", "Behind their ears"), 1,
                "Dogs primarily cool down by panting, with minor sweating only through their paw pads."));
        questions.add(new Question("DOGS", "EN",
                "What range of colors can dogs primarily perceive due to their dichromatic vision?",
                List.of("Shades of blue and yellow", "Shades of red and green", "Only grayscale"), 0,
                "Choose blue or yellow toys instead of red ones so your dog can easily spot them on green grass."));
        questions.add(new Question("DOGS", "EN",
                "Which compound found in chocolate is highly toxic to dogs?",
                List.of("Lactose", "Fructose", "Theobromine"), 2,
                "Never share chocolate or cocoa products with dogs; dark chocolate contains the highest levels of theobromine."));
        questions.add(new Question("DOGS", "EN",
                "How many permanent teeth does a healthy adult dog have in total?",
                List.of("32 teeth", "42 teeth", "48 teeth"), 1,
                "Regular tooth brushing and dental chews help prevent tartar buildup across all 42 adult teeth."));
        questions.add(new Question("DOGS", "EN",
                "Which dog breed is known for not barking conventionally and instead making a sound similar to yodeling?",
                List.of("Basenji", "Shiba Inu", "Whippet"), 0,
                "Every breed communicates differently; learning your dog's vocalizations strengthens your bond."));
        questions.add(new Question("DOGS", "EN",
                "What is the normal resting body temperature of an adult dog?",
                List.of("Between 36.0 °C and 37.2 °C", "Between 38.0 °C and 39.2 °C", "Between 40.0 °C and 41.0 °C"), 1,
                "A dog's normal temperature is higher than a human's; readings above 39.5 °C require veterinary attention."));
        questions.add(new Question("DOGS", "EN",
                "What is the function of the vomeronasal organ (or Jacobson's organ) located in the roof of a dog's mouth?",
                List.of("Regulating saliva production during digestion", "Detecting pheromones and chemical signals", "Balancing internal ear pressure"), 1,
                "Allowing your dog time to sniff during walks provides essential mental stimulation."));
        questions.add(new Question("DOGS", "EN",
                "What physical trait distinguishes the Chow Chow and the Shar Pei from the vast majority of other dog breeds?",
                List.of("They lack retractable claws on their hind legs", "They have a blue-black tongue", "They possess a double row of incisor teeth"), 1,
                "Extra pigment in the tongue is natural in these breeds, though any new dark spots should be checked by a vet."));
        questions.add(new Question("DOGS", "EN",
                "What was the name of the Soviet stray dog that became the first living creature to orbit the Earth in 1957?",
                List.of("Belka", "Strelka", "Laika"), 2,
                "Laika was rescued from the streets of Moscow; adopting shelter dogs gives stray animals a loving home."));
        questions.add(new Question("DOGS", "EN",
                "Which eye structure allows dogs to see much better than humans in low-light conditions?",
                List.of("The tapetum lucidum", "The fovea centralis", "The ciliary body"), 0,
                "Even with good night vision, always use reflective gear or LED collars during evening walks."));
        questions.add(new Question("DOGS", "EN",
                "Approximately how long is a female dog's gestation period?",
                List.of("About 45 days", "About 63 days", "About 90 days"), 1,
                "Spaying and neutering help prevent unwanted litters and reduce shelter overpopulation."));
        questions.add(new Question("DOGS", "EN",
                "What does a dog's yawn generally indicate when it is not sleepy and hasn't just woken up?",
                List.of("A calming signal in response to stress or discomfort", "A direct invitation to play or run", "A lack of oxygen due to overheating"), 0,
                "Recognizing subtle calming signals like yawning or lip-licking helps you keep your dog comfortable."));
        questions.add(new Question("DOGS", "EN",
                "Which breed is recognized as the fastest in the world, capable of reaching speeds of around 72 km/h (45 mph)?",
                List.of("Greyhound", "Weimaraner", "Doberman Pinscher"), 0,
                "Despite their sprinting speed, retired greyhounds are famously gentle 'couch potatoes' indoors."));
        questions.add(new Question("DOGS", "EN",
                "What unique physical feature on every dog is equivalent to a human fingerprint?",
                List.of("The pattern of spots on the roof of their mouth", "The pattern of ridges and creases on their nose", "The exact shape of the folds in their ears"), 1,
                "While nose prints are unique, microchipping remains the most reliable way to reunite lost pets with their families."));
        questions.add(new Question("DOGS", "EN",
                "Which giant breed originating in Switzerland is historically famous for rescuing people lost in the snow of the Alps?",
                List.of("Newfoundland", "Saint Bernard", "Great Dane"), 1,
                "Giant breeds require joint care, tailored nutrition, and plenty of space to thrive."));
        questions.add(new Question("DOGS", "EN",
                "Why are puppies born with their eyes and ear canals completely closed?",
                List.of("To prevent infections from amniotic fluid during birth", "Because their nervous system is still immature and finishes developing after birth", "Because their skull does not yet have room to house the eyeballs"), 1,
                "Puppies should stay with their mother and littermates for at least 8 weeks for healthy neurological and social development."));
        questions.add(new Question("DOGS", "EN",
                "Which Mexican dog breed is almost completely hairless due to a dominant genetic mutation?",
                List.of("Chihuahua", "Xoloitzcuintli", "Rhodesian Ridgeback"), 1,
                "Hairless breeds need pet-safe sunscreen in summer and warm coats in winter to protect their skin."));
        questions.add(new Question("DOGS", "EN",
                "What function do the vibrissae (whiskers) located on a dog's muzzle and above its eyes serve?",
                List.of("Protecting the skin from sunburn", "Acting as tactile sensors that detect air currents and nearby objects", "Filtering out dust before it enters the nostrils"), 1,
                "Never trim or pluck a dog's whiskers, as they rely on them for spatial awareness."));
        questions.add(new Question("DOGS", "EN",
                "From which wild species are all modern domestic dogs directly descended?",
                List.of("The Eurasian golden jackal", "An extinct population of gray wolf", "The common red fox"), 1,
                "Thousands of years of domestication shaped dogs to thrive on human companionship and positive reinforcement."));
        questions.add(new Question("DOGS", "EN",
                "Why do dogs often walk in circles before lying down to sleep?",
                List.of("To stimulate blood circulation in their paws", "It is an inherited instinct to flatten grass and check for potential dangers", "To align their body with the Earth's magnetic field"), 1,
                "Providing a soft, quiet bed in a draft-free corner satisfies your dog's natural nesting instinct."));

        questions.add(new Question("CATS", "EN",
                "What taste sensation are cats unable to detect due to a genetic mutation in their taste receptors?",
                List.of("Bitterness", "Sweetness", "Saltiness"), 1,
                "Cats are obligate carnivores and have no nutritional need for sugary or carbohydrate-rich human foods."));
        questions.add(new Question("CATS", "EN",
                "How many toes does a typical domestic cat have in total across all four paws?",
                List.of("16 toes", "18 toes", "20 toes"), 1,
                "Cats have 5 toes on each front paw and 4 on each back paw; regular nail trims prevent painful ingrown claws."));
        questions.add(new Question("CATS", "EN",
                "What is the scientific term for a group of cats?",
                List.of("A pack", "A parliament", "A clowder"), 2,
                "When introducing a new cat to a multi-cat household, do so gradually using separate safe rooms."));
        questions.add(new Question("CATS", "EN",
                "Which anatomical feature allows cats to squeeze through any opening their head can fit into?",
                List.of("Their free-floating collarbones (clavicles)", "Their hollow leg bones", "Their lack of a sternum"), 0,
                "Always secure windows and balconies with protective cat netting to prevent accidental falls."));
        questions.add(new Question("CATS", "EN",
                "How many permanent teeth does an adult domestic cat have?",
                List.of("26 teeth", "30 teeth", "36 teeth"), 1,
                "Annual dental checkups help detect feline dental disease early, as cats often hide oral pain."));
        questions.add(new Question("CATS", "EN",
                "Which cat breed is naturally tailless due to a spontaneous genetic mutation originating on an island in the Irish Sea?",
                List.of("Scottish Fold", "Abyssinian", "Manx"), 2,
                "A cat's tail is vital for balance and body language; never pull or hold a cat by its tail."));
        questions.add(new Question("CATS", "EN",
                "What is the primary purpose of a cat's slow blink directed at a human or another cat?",
                List.of("Clearing dust from the cornea", "Communicating trust, affection, and non-aggression", "Adjusting pupil dilation to bright light"), 1,
                "Try slow-blinking back at your cat—it is one of the best ways to signal safety and affection."));
        questions.add(new Question("CATS", "EN",
                "Approximately what percentage of their lives do domestic cats spend sleeping?",
                List.of("About 40%", "About 50%", "About 70%"), 2,
                "Cats sleep 12–16 hours a day, so provide cozy elevated perches alongside daily interactive play sessions."));
        questions.add(new Question("CATS", "EN",
                "What is the name of the first cat launched into space by France in 1963?",
                List.of("Félicette", "Belka", "Minette"), 0,
                "Félicette was a stray Parisian tuxedo cat; shelter cats are full of personality and resilience."));
        questions.add(new Question("CATS", "EN",
                "What are the backward-facing spines on a cat's tongue called that help with grooming and stripping meat from bones?",
                List.of("Villi", "Papillae", "Cilia"), 1,
                "Brushing your cat regularly reduces hairballs caused by swallowed fur during self-grooming."));
        questions.add(new Question("CATS", "EN",
                "Which common household flower is fatally toxic to cats, even in tiny amounts like pollen or vase water?",
                List.of("Roses", "Orchids", "Lilies"), 2,
                "Keep all true lilies out of homes with cats, as even grooming a tiny amount of pollen can cause acute kidney failure."));
        questions.add(new Question("CATS", "EN",
                "What is a cat's normal resting heart rate in beats per minute?",
                List.of("60 to 90 bpm", "140 to 220 bpm", "250 to 300 bpm"), 1,
                "Stress at vet clinics can raise heart rate further; carrier training at home makes visits much calmer."));
        questions.add(new Question("CATS", "EN",
                "Why do adult domestic cats typically meow at humans, whereas they rarely meow at other adult cats?",
                List.of("They learned it is an effective way to get human attention and resources", "Their vocal cords only develop fully around humans", "Other cats cannot hear the frequency of a meow"), 0,
                "Responding consistently to your cat's vocal cues builds a rich, two-way communication routine."));
        questions.add(new Question("CATS", "EN",
                "Which wild feline species is the direct ancestor of the modern domestic cat?",
                List.of("The Eurasian lynx", "The ocelot", "The African wildcat (Felis lybica)"), 2,
                "Indoor cats still retain strong hunting instincts—use wand toys to mimic prey and prevent boredom."));
        questions.add(new Question("CATS", "EN",
                "What is the name of the reflex that allows a falling cat to twist its body and land on its feet?",
                List.of("The righting reflex", "The Moro reflex", "The vestibulo-ocular reflex"), 0,
                "Despite the righting reflex, falls from high windows ('high-rise syndrome') cause severe injuries; always screen windows."));
        questions.add(new Question("CATS", "EN",
                "Which ancient civilization worshipped cats as sacred animals and associated them with the goddess Bastet?",
                List.of("Ancient Rome", "Ancient Egypt", "Mesopotamia"), 1,
                "Treating cats with patience and respect on their own terms earns lifelong loyalty."));
        questions.add(new Question("CATS", "EN",
                "What is the frequency range (in Hertz) of a domestic cat's purr, which is believed to promote tissue healing?",
                List.of("5 to 15 Hz", "200 to 400 Hz", "25 to 150 Hz"), 2,
                "Cats mostly purr when content, though they also purr to self-soothe when stressed or in pain."));
        questions.add(new Question("CATS", "EN",
                "Which cat breed is known for having folded ears caused by a dominant gene affecting cartilage?",
                List.of("Scottish Fold", "Maine Coon", "Ragdoll"), 0,
                "Always prioritize animal health and ethical adoption over extreme physical traits when choosing a companion."));
        questions.add(new Question("CATS", "EN",
                "What is the name of the third eyelid that moves diagonally across a cat's eye to protect and moisten it?",
                List.of("The nictitating membrane", "The sclera", "The conjunctiva"), 0,
                "If a cat's third eyelid remains visibly raised when awake, schedule a vet checkup as it can signal illness."));
        questions.add(new Question("CATS", "EN",
                "Which cat breed holds the Guinness World Record for being the longest domestic cat breed?",
                List.of("Siamese", "Sphynx", "Maine Coon"), 2,
                "Large cats need sturdy, tall scratching posts so they can stretch their spine completely."));

        questions.add(new Question("BIRDS", "EN",
                "Which common fruit contains a compound called persin that is highly toxic to pet birds?",
                List.of("Banana", "Avocado", "Blueberry"), 1,
                "Never feed avocado, chocolate, caffeine, or onion to pet birds—even small bites can be fatal."));
        questions.add(new Question("BIRDS", "EN",
                "What is the name of the vocal organ located at the base of a bird's trachea that allows parrots to mimic human speech?",
                List.of("The larynx", "The pharynx", "The syrinx"), 2,
                "Talking to your bird gently every day provides social enrichment, whether or not they choose to mimic words."));
        questions.add(new Question("BIRDS", "EN",
                "Which small Australian parrot is the most popular pet bird species in the world?",
                List.of("The budgerigar (budgie)", "The cockatiel", "The lovebird"), 0,
                "Budgies are highly social flock birds that thrive best with a companion and plenty of out-of-cage flight time."));
        questions.add(new Question("BIRDS", "EN",
                "Why are non-stick cookware fumes (like overheated Teflon) fatal to pet birds?",
                List.of("The fumes instantly paralyze their digestive tract", "Birds have an extremely efficient respiratory system that rapidly absorbs toxic gases", "The particles coat their feathers and cause hypothermia"), 1,
                "Avoid PTFE/PFOA non-stick pans, aerosols, and scented candles near birds; use stainless steel or cast iron instead."));
        questions.add(new Question("BIRDS", "EN",
                "How are a parrot's toes arranged to help them climb and grasp objects?",
                List.of("Three toes pointing forward and one pointing backward", "All four toes pointing forward", "Two toes pointing forward and two pointing backward (zygodactyl)"), 2,
                "Provide natural wooden perches of varying diameters to exercise your bird's zygodactyl feet and prevent arthritis."));
        questions.add(new Question("BIRDS", "EN",
                "What is the fleshy, waxy structure located above the beak of budgerigars and parrots that often indicates sex in budgies?",
                List.of("The cere", "The wattle", "The comb"), 0,
                "Changes in cere color or texture in adult birds can sometimes indicate hormonal shifts or health issues."));
        questions.add(new Question("BIRDS", "EN",
                "Which African parrot species is famous for having the cognitive ability of a human toddler and a vocabulary of hundreds of words?",
                List.of("Senegal Parrot", "African Grey Parrot", "Meyer's Parrot"), 1,
                "Highly intelligent parrots need daily foraging puzzles and social interaction to prevent feather plucking."));
        questions.add(new Question("BIRDS", "EN",
                "What is the primary function of a cuttlebone placed inside a pet bird's cage?",
                List.of("Acting as a sponge to absorb excess moisture in the cage", "Serving as nesting material for female birds", "Providing a rich source of calcium and helping keep the beak trimmed"), 2,
                "Always offer a cuttlebone or mineral block so your bird can self-regulate its calcium intake."));
        questions.add(new Question("BIRDS", "EN",
                "What are newly growing feathers encased in a protective keratin sheath called?",
                List.of("Pin feathers (or blood feathers)", "Down feathers", "Contour feathers"), 0,
                "Pin feathers are sensitive because they contain a blood supply; handle molting birds with extra gentleness."));
        questions.add(new Question("BIRDS", "EN",
                "What does it generally mean when a pet parrot grinds its beak softly before going to sleep?",
                List.of("It is experiencing severe dental pain", "It feels safe, relaxed, and content", "It is preparing to regurgitate food out of stress"), 1,
                "Soft beak grinding at bedtime is a classic sign that your bird feels secure in its environment."));
        questions.add(new Question("BIRDS", "EN",
                "Which small crested parrot native to Australia is known for whistling tunes and having bright orange cheek patches?",
                List.of("Sun Conure", "Eclectus Parrot", "Cockatiel"), 2,
                "Cockatiels can live 15–25 years; adopting a bird is a long-term commitment to daily care and companionship."));
        questions.add(new Question("BIRDS", "EN",
                "What is the name of the muscular pouch near a bird's throat used to temporarily store and soften food before digestion?",
                List.of("The crop", "The gizzard", "The cloaca"), 0,
                "Fresh water should be changed at least once or twice daily to prevent bacterial growth in the crop."));
        questions.add(new Question("BIRDS", "EN",
                "Why should mirrors generally be avoided as toys for solitary pet birds like budgies or cockatiels?",
                List.of("Birds cannot see their own reflection due to ultraviolet vision", "The bird may become obsessed with its reflection, leading to stress and behavioral issues", "The glass reflects light at a frequency that damages their retinas"), 1,
                "Replace mirrors with shreddable paper, wood, and foraging toys that stimulate natural behaviors."));
        questions.add(new Question("BIRDS", "EN",
                "Which parrot species exhibits extreme sexual dimorphism, where males are bright green and females are vibrant red and blue?",
                List.of("Scarlet Macaw", "Blue-and-gold Macaw", "Eclectus Parrot"), 2,
                "Eclectus parrots have an unusually long digestive tract and require plenty of fresh fruits and vegetables."));
        questions.add(new Question("BIRDS", "EN",
                "What gland located near the base of a bird's tail produces oil used during preening to waterproof feathers?",
                List.of("The uropygial gland (preen gland)", "The sebaceous gland", "The adrenal gland"), 0,
                "Offer shallow bathing dishes or gentle misting with lukewarm water to support healthy feather preening."));
        questions.add(new Question("BIRDS", "EN",
                "How long can large pet parrots like Macaws and Cockatoos live in captivity with proper care?",
                List.of("15 to 20 years", "50 to 80 years or more", "25 to 30 years"), 1,
                "Because large parrots live for decades, responsible owners plan ahead for their lifelong care."));
        questions.add(new Question("BIRDS", "EN",
                "Which small songbird, originally native to the Macaronesian islands, has been bred in captivity for centuries for its singing ability?",
                List.of("Zebra Finch", "Java Sparrow", "Domestic Canary"), 2,
                "Canaries need wide horizontal flight cages rather than tall narrow ones so they can fly between perches."));
        questions.add(new Question("BIRDS", "EN",
                "What behavior in pet parrots involves rapid pupil dilation and contraction to express excitement, curiosity, or aggression?",
                List.of("Eye pinning", "Head bobbing", "Beak clicking"), 0,
                "Observing body language like eye pinning and flared tail feathers helps you respect a parrot's boundaries."));
        questions.add(new Question("BIRDS", "EN",
                "Why is an all-seed diet considered unhealthy as the sole nutrition for most pet parrots?",
                List.of("Seeds contain natural toxins that accumulate in the liver over time", "It is excessively high in fat and deficient in essential vitamins like Vitamin A and calcium", "Parrots lack the digestive enzymes needed to break down seed hulls"), 1,
                "Base your parrot's diet on formulated pellets and fresh vegetables, reserving seeds as training treats."));
        questions.add(new Question("BIRDS", "EN",
                "Which small, stocky African parrot species is famous for forming strong, affectionate pair bonds?",
                List.of("Lovebird (Agapornis)", "Quaker Parrot", "Lorikeet"), 0,
                "Lovebirds are active and curious; provide plenty of safe chewable toys and supervised time outside the cage."));

        repository.insertQuestions(questions);
    }
}