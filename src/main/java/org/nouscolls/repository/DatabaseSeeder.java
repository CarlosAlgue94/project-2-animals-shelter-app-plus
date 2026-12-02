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

        questions.add(new Question("DOGS", "CA",
                "Quina és l'única part del cos on els gossos tenen glàndules sudorípares funcionals per regular la temperatura?",
                List.of("A la llengua i el musell", "Als coixinets de les potes", "Darrere les orelles"), 1,
                "Els gossos es refreden principalment panteixant i suant lleugerament només pels coixinets de les potes."));
        questions.add(new Question("DOGS", "CA",
                "Quina gamma de colors poden percebre principalment els gossos a causa de la seva visió dicromàtica?",
                List.of("Tons de blau i groc", "Tons de vermell i verd", "Només escala de grisos"), 0,
                "Tria joguines blaves o grogues en lloc de vermelles perquè el teu gos les vegi fàcilment sobre l'herba verda."));
        questions.add(new Question("DOGS", "CA",
                "Quin compost present a la xocolata és altament tòxic per als gossos?",
                List.of("Lactosa", "Fructosa", "Teobromina"), 2,
                "No donis mai xocolata ni cacau als gossos; la xocolata negra conté els nivells més alts de teobromina."));
        questions.add(new Question("DOGS", "CA",
                "Quantes dents permanents té en total un gos adult sa?",
                List.of("32 dents", "42 dents", "48 dents"), 1,
                "Raspallar-li les dents regularment ajuda a prevenir la tosca a les seves 42 dents d'adult."));
        questions.add(new Question("DOGS", "CA",
                "Quina raça de gos és coneguda per no bordar de manera convencional i emetre en canvi un so semblant al cant tirolès?",
                List.of("Basenji", "Shiba Inu", "Whippet"), 0,
                "Cada raça es comunica a la seva manera; aprendre el llenguatge del teu gos enforteix el vincle."));
        questions.add(new Question("DOGS", "CA",
                "Quina és la temperatura corporal normal en repòs d'un gos adult?",
                List.of("Entre 36,0 °C i 37,2 °C", "Entre 38,0 °C i 39,2 °C", "Entre 40,0 °C i 41,0 °C"), 1,
                "La temperatura normal d'un gos és més alta que la humana; per sobre de 39,5 °C cal anar al veterinari."));
        questions.add(new Question("DOGS", "CA",
                "Quina funció té l'òrgan vomeronasal (o òrgan de Jacobson) situat al paladar dels gossos?",
                List.of("Regular la producció de saliva", "Detectar feromones i senyals químics", "Equilibrar la pressió interna de l'oïda"), 1,
                "Deixar que el teu gos ensumi durant els passejos li aporta una estimulació mental essencial."));
        questions.add(new Question("DOGS", "CA",
                "Quin tret físic distingeix el Chow Chow i el Shar Pei de la gran majoria de races de gossos?",
                List.of("No tenen ungles retràctils a les potes del darrere", "Tenen la llengua de color blau fosc o negre", "Tenen una doble filera d'incisius"), 1,
                "Aquest pigment és natural en aquestes races, però qualsevol taca fosca nova l'ha de revisar un veterinari."));
        questions.add(new Question("DOGS", "CA",
                "Com es deia la gossa de carrer soviètica que es va convertir en el primer ésser viu a orbitar la Terra el 1957?",
                List.of("Belka", "Strelka", "Laika"), 2,
                "Laika va ser rescatada dels carrers de Moscou; adoptar gossos de refugi dona una nova vida als animals abandonats."));
        questions.add(new Question("DOGS", "CA",
                "Quina estructura ocular permet als gossos veure-hi molt millor que els humans en condicions de poca llum?",
                List.of("El tapetum lucidum", "La fòvea central", "El cos ciliar"), 0,
                "Tot i la seva bona visió nocturna, fes servir sempre collars reflectors o LED als passejos nocturns."));
        questions.add(new Question("DOGS", "CA",
                "Quant dura aproximadament el període de gestació d'una gossa?",
                List.of("Uns 45 dies", "Uns 63 dies", "Uns 90 dies"), 1,
                "L'esterilització ajuda a prevenir camades no desitjades i redueix la superpoblació als refugis."));
        questions.add(new Question("DOGS", "CA",
                "Què indica generalment el badall d'un gos quan no té son ni s'acaba de despertar?",
                List.of("Un senyal de calma davant l'estrès o la incomoditat", "Una invitació directa a jugar o córrer", "Manca d'oxigen per sobreescalfament"), 0,
                "Reconèixer senyals de calma subtils com badallar o llepar-se el musell t'ajuda a mantenir el teu gos tranquil."));
        questions.add(new Question("DOGS", "CA",
                "Quina raça està reconeguda com la més ràpida del món, capaç d'assolir velocitats d'uns 72 km/h?",
                List.of("Llebrer anglès (Greyhound)", "Brac de Weimar", "Dòberman"), 0,
                "Tot i la seva velocitat, els llebrers retirats són famosos per ser tranquil·líssims i afectuosos a casa."));
        questions.add(new Question("DOGS", "CA",
                "Quin tret físic únic de cada gos equival a l'empremta dactilar humana?",
                List.of("El patró de taques al paladar", "El patró de solcs i plecs de la seva trufa (nas)", "La forma exacta dels plecs de les orelles"), 1,
                "Tot i que la trufa és única, el microxip continua sent el mètode més segur per recuperar un gos perdut."));
        questions.add(new Question("DOGS", "CA",
                "Quina raça gegant originària de Suïssa és històricament famosa per rescatar persones perdudes a la neu dels Alps?",
                List.of("Terranova", "Sant Bernat", "Gran Danès"), 1,
                "Les races gegants requereixen cura articular, alimentació adaptada i molt espai per viure bé."));
        questions.add(new Question("DOGS", "CA",
                "Per què els cadells neixen amb els ulls i els canals auditius completament tancats?",
                List.of("Per evitar infeccions pel líquid amniòtic", "Perquè el seu sistema nerviós encara és immadur i s'acaba de desenvolupar després de néixer", "Perquè el crani encara no té espai per als globus oculars"), 1,
                "Els cadells han de quedar-se amb la mare i els germans almenys 8 setmanes per a un bon desenvolupament social."));
        questions.add(new Question("DOGS", "CA",
                "Quina raça mexicana gairebé no té pèl a causa d'una mutació genètica dominant?",
                List.of("Chihuahua", "Xoloitzcuintle", "Rhodesian Ridgeback"), 1,
                "Els gossos sense pèl necessiten protector solar apte per a mascotes a l'estiu i abric a l'hivern."));
        questions.add(new Question("DOGS", "CA",
                "Quina funció tenen les vibrisses (bigotis) situades al musell i sobre els ulls d'un gos?",
                List.of("Protegir la pell de les cremades solars", "Actuar com a sensors tàctils que detecten corrents d'aire i objectes propers", "Filtrar la pols abans que entri als narius"), 1,
                "No retallis ni arrenquis mai els bigotis d'un gos, ja que els necessita per orientar-se."));
        questions.add(new Question("DOGS", "CA",
                "De quina espècie silvestre descendeixen directament tots els gossos domèstics actuals?",
                List.of("Del xacal daurat eurasiàtic", "D'una població extinta de llop gris", "De la guineu roja comuna"), 1,
                "Milers d'anys de domesticació han fet que els gossos prosperin amb la companyia humana i el reforç positiu."));
        questions.add(new Question("DOGS", "CA",
                "Per què els gossos solen donar voltes en cercle abans d'estirar-se a dormir?",
                List.of("Per estimular la circulació sanguínia a les potes", "És un instint heretat per aixafar l'herba i comprovar que no hi hagi perills", "Per alinear el cos amb el camp magnètic terrestre"), 1,
                "Oferir-li un llit tou i tranquil en un racó sense corrents d'aire satisfà el seu instint natural."));

        questions.add(new Question("CATS", "CA",
                "Quin sabor no poden detectar els gats a causa d'una mutació genètica als seus receptors gustatius?",
                List.of("Amarg", "Dolç", "Salat"), 1,
                "Els gats són carnívors estrictes i no tenen cap necessitat nutricional d'aliments ensucrats."));
        questions.add(new Question("CATS", "CA",
                "Quants dits té en total un gat domèstic habitual entre les quatre potes?",
                List.of("16 dits", "18 dits", "20 dits"), 1,
                "Tenen 5 dits a cada pota davantera i 4 a cada posterior; tallar-los les puntes de les ungles evita que se'ls clavin."));
        questions.add(new Question("CATS", "CA",
                "Com s'anomena científicament un grup de gats en anglès/etologia?",
                List.of("Ramat", "Parlament", "Colònia (o clowder)"), 2,
                "Quan introdueixis un gat nou a casa, fes-ho de manera gradual fent servir habitacions separades."));
        questions.add(new Question("CATS", "CA",
                "Quina característica anatòmica permet als gats passar per qualsevol obertura on els càpiga el cap?",
                List.of("Les clavícules flotants no unides directament a l'esquelet", "Els ossos buits de les potes", "La manca d'estèrnum"), 0,
                "Protegeix sempre finestres i balcons amb xarxes per a gats per evitar caigudes accidentals."));
        questions.add(new Question("CATS", "CA",
                "Quantes dents permanents té un gat domèstic adult?",
                List.of("26 dents", "30 dents", "36 dents"), 1,
                "Les revisions dentals anuals ajuden a detectar problemes bucals a temps, ja que els gats amaguen el dolor."));
        questions.add(new Question("CATS", "CA",
                "Quina raça de gat no té cua de manera natural a causa d'una mutació originada a una illa del mar d'Irlanda?",
                List.of("Scottish Fold", "Abissini", "Manx"), 2,
                "La cua del gat és vital per a l'equilibri i la comunicació; no estiris mai un gat per la cua."));
        questions.add(new Question("CATS", "CA",
                "Quin és el propòsit principal del parpelleig lent d'un gat dirigit a una persona o a un altre gat?",
                List.of("Netejar pols de la còrnia", "Comunicar confiança, afecte i absència d'agressivitat", "Ajustar la pupil·la a la llum intensa"), 1,
                "Torna-li el parpelleig lent al teu gat: és una de les millors maneres de transmetre-li seguretat."));
        questions.add(new Question("CATS", "CA",
                "Quin percentatge aproximat de la seva vida passen dormint els gats domèstics?",
                List.of("Al voltant del 40%", "Al voltant del 50%", "Al voltant del 70%"), 2,
                "Els gats dormen entre 12 i 16 hores al dia; ofereix-los llocs alts i còmodes i estones de joc diari."));
        questions.add(new Question("CATS", "CA",
                "Com es deia la primera gata llançada a l'espai per França l'any 1963?",
                List.of("Félicette", "Belka", "Minette"), 0,
                "Félicette era una gata de carrer de París; els gats de refugi tenen una personalitat i resiliència admirables."));
        questions.add(new Question("CATS", "CA",
                "Com s'anomenen les petites espines orientades cap enrere de la llengua del gat que l'ajuden a empolainar-se?",
                List.of("Vellositats", "Papil·les filiformes", "Cilis"), 1,
                "Raspallar el teu gat sovint redueix les boles de pèl que s'empassa quan es neteja."));
        questions.add(new Question("CATS", "CA",
                "Quina flor domèstica habitual és mortalment tòxica per als gats, fins i tot en quantitats mínimes de pol·len o aigua del gerro?",
                List.of("Roses", "Orquídies", "Lliris (Lilium)"), 2,
                "No tinguis mai lliris a casa si convius amb gats: fins i tot llepar una mica de pol·len pot provocar fallada renal."));
        questions.add(new Question("CATS", "CA",
                "Quina és la freqüència cardíaca normal en repòs d'un gat en batecs per minut?",
                List.of("De 60 a 90 bpm", "De 140 a 220 bpm", "De 250 a 300 bpm"), 1,
                "L'estrès al veterinari pot accelerar-li el pols; acostumar-lo al transportí a casa fa les visites molt més tranquil·les."));
        questions.add(new Question("CATS", "CA",
                "Per què els gats domèstics adults solen miolar als humans mentre que gairebé mai miolen a altres gats adults?",
                List.of("Han après que és una manera efectiva d'aconseguir atenció i recursos dels humans", "Les seves cordes vocals només es desenvolupen amb humans", "Altres gats no senten la freqüència del miol"), 0,
                "Respondre amb coherència als senyals vocals del teu gat crea una comunicació molt rica."));
        questions.add(new Question("CATS", "CA",
                "Quina espècie de felí silvestre és l'avantpassat directe del gat domèstic modern?",
                List.of("El linx eurasiàtic", "L'ocelot", "El gat salvatge africà (Felis lybica)"), 2,
                "Els gats d'interior conserven l'instint caçador: fes servir canyes amb plomes per estimular-los."));
        questions.add(new Question("CATS", "CA",
                "Com s'anomena el reflex que permet a un gat que cau girar el cos a l'aire i aterrar de peus?",
                List.of("Reflex de redreçament", "Reflex de Moro", "Reflex vestíbul-ocular"), 0,
                "Tot i aquest reflex, les caigudes des de finestres altes causen lesions greus; posa sempre mosquiteres o xarxes."));
        questions.add(new Question("CATS", "CA",
                "Quina civilització antiga venerava els gats com a animals sagrats i els associava a la deessa Bastet?",
                List.of("L'antiga Roma", "L'antic Egipte", "Mesopotàmia"), 1,
                "Tractar els gats amb paciència i respecte al seu espai et farà guanyar la seva confiança per sempre."));
        questions.add(new Question("CATS", "CA",
                "Quin és el rang de freqüència (en Hertz) del ronc d'un gat domèstic, que es creu que afavoreix la regeneració de teixits?",
                List.of("De 5 a 15 Hz", "De 200 a 400 Hz", "De 25 a 150 Hz"), 2,
                "Els gats ronquen sobretot quan estan feliços, però també ho fan per calmar-se si tenen dolor o estrès."));
        questions.add(new Question("CATS", "CA",
                "Quina raça de gat és coneguda per tenir les orelles plegades cap endavant per un gen dominant que afecta el cartílag?",
                List.of("Scottish Fold", "Maine Coon", "Ragdoll"), 0,
                "Prioritza sempre la salut animal i l'adopció ètica per sobre dels trets físics extrems."));
        questions.add(new Question("CATS", "CA",
                "Com s'anomena la tercera parpella que es desplaça diagonalment sobre l'ull del gat per protegir-lo i humitejar-lo?",
                List.of("Membrana nictitant", "Escleròtica", "Conjuntiva"), 0,
                "Si la tercera parpella es manté visible quan el gat està despert, consulta el veterinari."));
        questions.add(new Question("CATS", "CA",
                "Quina raça de gat ostenta el rècord Guinness com la raça de gat domèstic més llarga?",
                List.of("Siamès", "Sphynx", "Maine Coon"), 2,
                "Els gats grans necessiten rascadors alts i estables per poder estirar completament l'esquena."));

        questions.add(new Question("BIRDS", "CA",
                "Quina fruita habitual conté un compost anomenat persina que és altament tòxic per als ocells de companyia?",
                List.of("Plàtan", "Alvocat", "Nabiu"), 1,
                "No donis mai alvocat, xocolata, cafeïna ni ceba als ocells: fins i tot petites quantitats poden ser mortals."));
        questions.add(new Question("BIRDS", "CA",
                "Com s'anomena l'òrgan vocal situat a la base de la tràquea dels ocells que permet als lloros imitar la veu humana?",
                List.of("Laringe", "Faringe", "Siringe"), 2,
                "Parlar-li amb suavitat cada dia aporta enriquiment social al teu ocell, tant si imita paraules com si no."));
        questions.add(new Question("BIRDS", "CA",
                "Quin petit lloro australià és l'espècie d'ocell de companyia més popular del món?",
                List.of("El periquito comú", "La nimfa (carolina)", "L'inseparable"), 0,
                "Els periquitos són ocells socials d'estol que viuen molt més feliços en parella i amb temps de vol fora de la gàbia."));
        questions.add(new Question("BIRDS", "CA",
                "Per què els vapors dels estris de cuina antiadherents sobreescalfats (com el tefló) són mortals per als ocells?",
                List.of("Paralitza instantàniament el seu sistema digestiu", "Els ocells tenen un sistema respiratori molt eficient que absorbeix ràpidament gasos tòxics", "Les partícules cobreixen les plomes i causen hipotèrmia"), 1,
                "Evita paelles amb PTFE/PFOA, aerosols i espelmes perfumades prop dels ocells; fes servir acer inoxidable o ferro colat."));
        questions.add(new Question("BIRDS", "CA",
                "Com estan disposats els dits d'un lloro per ajudar-lo a grimpar i agafar objectes?",
                List.of("Tres dits cap endavant i un cap enrere", "Els quatre dits cap endavant", "Dos dits cap endavant i dos cap enrere (zigodàctils)"), 2,
                "Ofereix perxes de fusta natural de diferents diàmetres per exercitar les seves potes zigodàctiles."));
        questions.add(new Question("BIRDS", "CA",
                "Com s'anomena l'estructura carnosa i cerosa situada sobre el bec dels periquitos i lloros que sovint indica el sexe?",
                List.of("Cera (cèrium)", "Barbeta", "Cresta"), 0,
                "Els canvis de color o textura a la cera d'ocells adults poden indicar canvis hormonals o de salut."));
        questions.add(new Question("BIRDS", "CA",
                "Quina espècie de lloro africà és famosa per tenir la capacitat cognitiva d'un infant petit i un vocabulari de centenars de paraules?",
                List.of("Lloro del Senegal", "Lloro gris africà (Iaco)", "Lloro de Meyer"), 1,
                "Els lloros molt intel·ligents necessiten jocs de farratge i interacció diària per evitar que s'arrenquin les plomes."));
        questions.add(new Question("BIRDS", "CA",
                "Quina és la funció principal d'un os de sípia col·locat dins la gàbia d'un ocell?",
                List.of("Absorbir l'excés d'humitat de la gàbia", "Servir de material per fer el niu", "Aportar calci i ajudar a mantenir el bec llimat"), 2,
                "Ofereix sempre un os de sípia o bloc mineral perquè l'ocell reguli la seva ingesta de calci."));
        questions.add(new Question("BIRDS", "CA",
                "Com s'anomenen les plomes noves en creixement embolicades en una funda protectora de queratina?",
                List.of("Plomes de canó (o de sang)", "Plomissol", "Plomes de contorn"), 0,
                "Les plomes en creixement són sensibles perquè tenen reg sanguini; manipula amb suavitat els ocells en muda."));
        questions.add(new Question("BIRDS", "CA",
                "Què significa generalment que un lloro grinyoli suaument el bec abans d'anar a dormir?",
                List.of("Que té un dolor dental greu", "Que se sent segur, relaxat i content", "Que està a punt de regurgitar per estrès"), 1,
                "El grinyol suau del bec a l'hora de dormir és un senyal clàssic que l'ocell se sent protegit."));
        questions.add(new Question("BIRDS", "CA",
                "Quin petit lloro amb cresta originari d'Austràlia és conegut per xiular melodies i tenir galtes taronges brillants?",
                List.of("Conure del sol", "Lloro Eclectus", "Nimfa (Nymphicus hollandicus)"), 2,
                "Les nimfes poden viure entre 15 i 25 anys; adoptar un ocell és un compromís a llarg termini."));
        questions.add(new Question("BIRDS", "CA",
                "Com s'anomena la bossa muscular prop de la gola de l'ocell on s'emmagatzema i s'estova temporalment l'aliment?",
                List.of("El pap", "El pedrer", "La cloaca"), 0,
                "Canvia l'aigua fresca almenys un o dos cops al dia per evitar infeccions al pap."));
        questions.add(new Question("BIRDS", "CA",
                "Per què s'han d'evitar generalment els miralls com a joguina per a ocells solitaris com periquitos o nimfes?",
                List.of("Perquè no veuen el seu reflex per la visió ultraviolada", "Perquè l'ocell es pot obsessionar amb el reflex i patir estrès o problemes de conducta", "Perquè el vidre fa malbé la retina"), 1,
                "Substitueix els miralls per joguines de fusta, paper per estripar i reptes per buscar menjar."));
        questions.add(new Question("BIRDS", "CA",
                "Quina espècie de lloro presenta un dimorfisme sexual extrem on els mascles són verd brillant i les femelles vermell i blau intens?",
                List.of("Guacamai escarlata", "Guacamai blau i groc", "Lloro Eclectus"), 2,
                "Els lloros Eclectus tenen un tracte digestiu molt llarg i necessiten abundant fruita i verdura fresca."));
        questions.add(new Question("BIRDS", "CA",
                "Quina glàndula situada prop de la base de la cua produeix l'oli que els ocells fan servir per impermeabilitzar les plomes?",
                List.of("Glàndula uropigial", "Glàndula sebàcia", "Glàndula suprarenal"), 0,
                "Ofereix banyeres poc profundes o polvorització suau amb aigua tèbia per afavorir la cura del plomatge."));
        questions.add(new Question("BIRDS", "CA",
                "Quants anys poden arribar a viure en captivitat grans lloros com els guacamais o les cacatues amb bones cures?",
                List.of("De 15 a 20 anys", "De 50 a 80 anys o més", "De 25 a 30 anys"), 1,
                "Com que viuen dècades, les persones responsables planifiquen la cura d'aquests ocells a molt llarg termini."));
        questions.add(new Question("BIRDS", "CA",
                "Quin petit ocell cantor, originari de les illes Macaronèsiques, s'ha criat durant segles pel seu cant?",
                List.of("Diamant mandarí", "Pardal de Java", "Canari domèstic"), 2,
                "Els canaris necessiten gàbies amples i horitzontals per poder volar d'una perxa a l'altra."));
        questions.add(new Question("BIRDS", "CA",
                "Com s'anomena el comportament dels lloros que consisteix a dilatar i contraure ràpidament la pupil·la per expressar emoció o alerta?",
                List.of("Flashing ocular (eye pinning)", "Balanceig de cap", "Espetec de bec"), 0,
                "Observar el llenguatge corporal ajuda a respectar els límits i el benestar del lloro."));
        questions.add(new Question("BIRDS", "CA",
                "Per què una dieta basada només en llavors és poc saludable per a la majoria de lloros domèstics?",
                List.of("Les llavors tenen toxines naturals que danyen el fetge", "És massa rica en greixos i deficient en vitamines essencials com la vitamina A i el calci", "Els lloros no poden digerir la closca de les llavors"), 1,
                "Basa la seva dieta en pinso extrusionat formulat i verdures fresques, reservant les llavors com a premi."));
        questions.add(new Question("BIRDS", "CA",
                "Quina espècie de petit lloro africà és famosa per formar vincles de parella molt estrets i afectuosos?",
                List.of("Inseparable (Agapornis)", "Cotorra argentina", "Lori"), 0,
                "Els inseparables són molt actius i curiosos; ofereix-los joguines segures per rosegar i temps de vol supervisat."));

        questions.add(new Question("DOGS", "ES",
                "¿Cuál es la única parte del cuerpo donde los perros tienen glándulas sudoríparas funcionales para regular su temperatura?",
                List.of("En la lengua y el hocico", "En las almohadillas de las patas", "Detrás de las orejas"), 1,
                "Los perros se refrescan principalmente jadeando, con una ligera sudoración solo a través de las almohadillas."));
        questions.add(new Question("DOGS", "ES",
                "¿Qué gama de colores pueden percibir principalmente los perros debido a su visión dicromática?",
                List.of("Tonos de azul y amarillo", "Tonos de rojo y verde", "Solo escala de grises"), 0,
                "Elige juguetes azules o amarillos en lugar de rojos para que tu perro los vea fácilmente sobre el césped."));
        questions.add(new Question("DOGS", "ES",
                "¿Qué compuesto presente en el chocolate resulta altamente tóxico para los perros?",
                List.of("Lactosa", "Fructosa", "Teobromina"), 2,
                "Nunca compartas chocolate ni cacao con los perros; el chocolate negro contiene los niveles más altos de teobromina."));
        questions.add(new Question("DOGS", "ES",
                "¿Cuántos dientes permanentes tiene en total un perro adulto sano?",
                List.of("32 dientes", "42 dientes", "48 dientes"), 1,
                "El cepillado dental regular ayuda a prevenir el sarro en sus 42 dientes de adulto."));
        questions.add(new Question("DOGS", "ES",
                "¿Qué raza de perro es conocida por no ladrar de forma convencional y emitir en su lugar un sonido similar al canto tirolés?",
                List.of("Basenji", "Shiba Inu", "Whippet"), 0,
                "Cada raza se comunica de forma distinta; conocer las vocalizaciones de tu perro fortalece vuestro vínculo."));
        questions.add(new Question("DOGS", "ES",
                "¿Cuál es la temperatura corporal normal de un perro adulto en reposo?",
                List.of("Entre 36,0 °C y 37,2 °C", "Entre 38,0 °C y 39,2 °C", "Entre 40,0 °C y 41,0 °C"), 1,
                "La temperatura normal de un perro es superior a la humana; por encima de 39,5 °C requiere atención veterinaria."));
        questions.add(new Question("DOGS", "ES",
                "¿Qué función cumple el órgano vomeronasal (u órgano de Jacobson) ubicado en el paladar de los perros?",
                List.of("Regular la producción de saliva", "Detectar feromonas y señales químicas", "Equilibrar la presión interna del oído"), 1,
                "Permitir que tu perro olfatee durante los paseos le proporciona una estimulación mental esencial."));
        questions.add(new Question("DOGS", "ES",
                "¿Qué rasgo físico distingue al Chow Chow y al Shar Pei de la gran mayoría de las demás razas de perros?",
                List.of("Carecen de uñas retráctiles en las patas traseras", "Tienen la lengua de color azul negro", "Poseen una doble fila de dientes incisivos"), 1,
                "Ese pigmento es natural en estas razas, aunque cualquier mancha oscura nueva debe revisarla un veterinario."));
        questions.add(new Question("DOGS", "ES",
                "¿Cuál fue el nombre de la perra callejera soviética que se convirtió en el primer ser vivo en orbitar la Tierra en 1957?",
                List.of("Belka", "Strelka", "Laika"), 2,
                "Laika fue rescatada de las calles de Moscú; adoptar perros de refugio da un hogar lleno de cariño a animales sin hogar."));
        questions.add(new Question("DOGS", "ES",
                "¿Qué estructura ocular permite a los perros ver mucho mejor que los humanos en condiciones de poca luz?",
                List.of("El tapetum lucidum", "La fóvea central", "El cuerpo ciliar"), 0,
                "Incluso con buena visión nocturna, usa siempre accesorios reflectantes o collares LED en los paseos nocturnos."));
        questions.add(new Question("DOGS", "ES",
                "¿Cuánto dura aproximadamente el periodo de gestación de una perra?",
                List.of("Unos 45 días", "Unos 63 días", "Unos 90 días"), 1,
                "La esterilización ayuda a evitar camadas no deseadas y reduce la sobrepoblación en los refugios."));
        questions.add(new Question("DOGS", "ES",
                "¿Qué indica generalmente el bostezo de un perro cuando no tiene sueño ni acaba de despertarse?",
                List.of("Una señal de calma ante estrés o incomodidad", "Una invitación directa a jugar o correr", "Falta de oxígeno por sobrecalentamiento"), 0,
                "Reconocer señales de calma sutiles como bostezar o lamerse el hocico ayuda a mantener cómodo a tu perro."));
        questions.add(new Question("DOGS", "ES",
                "¿Qué raza está reconocida como la más rápida del mundo, capaz de alcanzar velocidades de unos 72 km/h?",
                List.of("Galgo inglés (Greyhound)", "Braco de Weimar", "Dóberman"), 0,
                "A pesar de su velocidad en carrera, los galgos retirados son famosos por ser muy tranquilos y cariñosos en casa."));
        questions.add(new Question("DOGS", "ES",
                "¿Qué rasgo físico único de cada perro equivale a la huella dactilar en los humanos?",
                List.of("El patrón de manchas en el paladar", "El patrón de surcos y crestas de su trufa (nariz)", "La forma exacta de los pliegues de sus orejas"), 1,
                "Aunque la trufa es única, el microchip sigue siendo el método más fiable para reunir mascotas perdidas con su familia."));
        questions.add(new Question("DOGS", "ES",
                "¿Qué raza gigante originaria de Suiza es históricamente famosa por rescatar a personas perdidas en la nieve de los Alpes?",
                List.of("Terranova", "San Bernardo", "Gran Danés"), 1,
                "Las razas gigantes requieren cuidado articular, nutrición adaptada y mucho espacio para desarrollarse bien."));
        questions.add(new Question("DOGS", "ES",
                "¿Por qué los cachorros nacen con los ojos y los canales auditivos completamente cerrados?",
                List.of("Para evitar infecciones por el líquido amniótico", "Porque su sistema nervioso aún es inmaduro y termina de desarrollarse tras nacer", "Porque su cráneo aún no tiene espacio para alojar los globos oculares"), 1,
                "Los cachorros deben permanecer con su madre y camada al menos 8 semanas para un sano desarrollo neurológico y social."));
        questions.add(new Question("DOGS", "ES",
                "¿Qué raza mexicana carece casi por completo de pelaje debido a una mutación genética dominante?",
                List.of("Chihuahua", "Xoloitzcuintle", "Rhodesian Ridgeback"), 1,
                "Las razas sin pelo necesitan protector solar apto para mascotas en verano y abrigo en invierno."));
        questions.add(new Question("DOGS", "ES",
                "¿Qué función cumplen las vibrisas (bigotes) situadas en el hocico y sobre los ojos de un perro?",
                List.of("Proteger la piel de las quemaduras solares", "Actuar como sensores táctiles que detectan corrientes de aire y objetos cercanos", "Filtrar el polvo antes de que entre en las fosas nasales"), 1,
                "Nunca recortes ni arranques los bigotes de un perro, ya que los necesita para su orientación espacial."));
        questions.add(new Question("DOGS", "ES",
                "¿De qué especie silvestre descienden directamente todos los perros domésticos actuales?",
                List.of("Del chacal dorado euroasiático", "De una población extinta de lobo gris", "Del zorro rojo común"), 1,
                "Miles de años de domesticación moldearon a los perros para prosperar con la compañía humana y el refuerzo positivo."));
        questions.add(new Question("DOGS", "ES",
                "¿Por qué los perros suelen dar vueltas en círculo antes de acostarse a dormir?",
                List.of("Para estimular la circulación sanguínea en las patas", "Es un instinto heredado para aplastar la hierba y detectar posibles peligros", "Para alinear su cuerpo con el campo magnético terrestre"), 1,
                "Proporcionar una cama blanda y tranquila en un rincón sin corrientes satisface su instinto natural de descanso."));

        questions.add(new Question("CATS", "ES",
                "¿Qué sabor son incapaces de detectar los gatos debido a una mutación genética en sus receptores gustativos?",
                List.of("Amargo", "Dulce", "Salado"), 1,
                "Los gatos son carnívoros estrictos y no tienen ninguna necesidad nutricional de alimentos azucarados."));
        questions.add(new Question("CATS", "ES",
                "¿Cuántos dedos tiene en total un gato doméstico habitual entre sus cuatro patas?",
                List.of("16 dedos", "18 dedos", "20 dedos"), 1,
                "Tienen 5 dedos en cada pata delantera y 4 en cada trasera; recortar las puntas de las uñas evita uñas encarnadas."));
        questions.add(new Question("CATS", "ES",
                "¿Cuál es el término científico utilizado en etología para referirse a un grupo de gatos?",
                List.of("Jauría", "Parlamento", "Colonia (o clowder)"), 2,
                "Al introducir un gato nuevo en un hogar con más gatos, hazlo de forma gradual usando habitaciones separadas."));
        questions.add(new Question("CATS", "ES",
                "¿Qué característica anatómica permite a los gatos pasar por cualquier abertura por la que quepa su cabeza?",
                List.of("Sus clavículas flotantes no unidas rígidamente al esqueleto", "Sus huesos huecos en las patas", "Su falta de esternón"), 0,
                "Protege siempre ventanas y balcones con redes protectoras para evitar caídas accidentales."));
        questions.add(new Question("CATS", "ES",
                "¿Cuántos dientes permanentes tiene un gato doméstico adulto?",
                List.of("26 dientes", "30 dientes", "36 dientes"), 1,
                "Las revisiones dentales anuales ayudan a detectar enfermedades bucales a tiempo, ya que los gatos ocultan el dolor."));
        questions.add(new Question("CATS", "ES",
                "¿Qué raza de gato carece de cola de forma natural debido a una mutación originada en una isla del mar de Irlanda?",
                List.of("Scottish Fold", "Abisinio", "Manx"), 2,
                "La cola del gato es vital para su equilibrio y lenguaje corporal; nunca tires de un gato por la cola."));
        questions.add(new Question("CATS", "ES",
                "¿Cuál es el propósito principal del parpadeo lento de un gato dirigido a un humano o a otro gato?",
                List.of("Limpiar el polvo de la córnea", "Comunicar confianza, afecto y ausencia de agresión", "Ajustar la dilatación de la pupila a la luz"), 1,
                "Devuelve el parpadeo lento a tu gato: es una de las mejores formas de transmitirle seguridad y cariño."));
        questions.add(new Question("CATS", "ES",
                "¿Qué porcentaje aproximado de su vida pasan durmiendo los gatos domésticos?",
                List.of("Alrededor del 40%", "Alrededor del 50%", "Alrededor del 70%"), 2,
                "Los gatos duermen entre 12 y 16 horas al día; proporciónales lugares elevados y cómodos junto con juego diario."));
        questions.add(new Question("CATS", "ES",
                "¿Cómo se llamaba la primera gata lanzada al espacio por Francia en 1963?",
                List.of("Félicette", "Belka", "Minette"), 0,
                "Félicette era una gata callejera parisina; los gatos de refugio están llenos de personalidad y resiliencia."));
        questions.add(new Question("CATS", "ES",
                "¿Cómo se llaman las pequeñas espinas orientadas hacia atrás en la lengua del gato que ayudan en su acicalamiento?",
                List.of("Vellosidades", "Papilas filiformes", "Cilios"), 1,
                "Cepillar a tu gato con regularidad reduce las bolas de pelo causadas por el pelo ingerido al acicalarse."));
        questions.add(new Question("CATS", "ES",
                "¿Qué flor doméstica común es mortalmente tóxica para los gatos, incluso en cantidades mínimas de polen o agua del florero?",
                List.of("Rosas", "Orquídeas", "Lirios (Lilium)"), 2,
                "Mantén todos los lirios fuera de hogares con gatos: incluso acicalarse una pizca de polen puede causar fallo renal agudo."));
        questions.add(new Question("CATS", "ES",
                "¿Cuál es la frecuencia cardíaca normal en reposo de un gato en latidos por minuto?",
                List.of("De 60 a 90 lpm", "De 140 a 220 lpm", "De 250 a 300 lpm"), 1,
                "El estrés en la clínica puede elevar aún más su pulso; acostumbrarlo al transportín en casa hace las visitas más tranquilas."));
        questions.add(new Question("CATS", "ES",
                "¿Por qué los gatos domésticos adultos suelen maullar a los humanos mientras que rara vez maúllan a otros gatos adultos?",
                List.of("Han aprendido que es una forma eficaz de obtener atención y recursos humanos", "Sus cuerdas vocales solo se desarrollan junto a humanos", "Otros gatos no oyen la frecuencia del maullido"), 0,
                "Responder de forma coherente a las señales vocales de tu gato construye una comunicación muy enriquecedora."));
        questions.add(new Question("CATS", "ES",
                "¿Qué especie de felino silvestre es el antepasado directo del gato doméstico moderno?",
                List.of("El lince euroasiático", "El ocelote", "El gato montés africano (Felis lybica)"), 2,
                "Los gatos de interior conservan fuertes instintos de caza; usa juguetes tipo caña para estimularlos."));
        questions.add(new Question("CATS", "ES",
                "¿Cómo se llama el reflejo que permite a un gato que cae girar su cuerpo en el aire y aterrizar de pie?",
                List.of("Reflejo de enderezamiento", "Reflejo de Moro", "Reflejo vestíbulo-ocular"), 0,
                "A pesar de este reflejo, las caídas desde ventanas altas provocan lesiones graves; protege siempre tus ventanas."));
        questions.add(new Question("CATS", "ES",
                "¿Qué civilización antigua veneraba a los gatos como animales sagrados y los asociaba con la diosa Bastet?",
                List.of("Antigua Roma", "Antiguo Egipto", "Mesopotamia"), 1,
                "Tratar a los gatos con paciencia y respeto en sus propios términos te hará ganar su lealtad de por vida."));
        questions.add(new Question("CATS", "ES",
                "¿Cuál es el rango de frecuencia (en Hercios) del ronroneo de un gato doméstico, que se cree favorece la curación de tejidos?",
                List.of("De 5 a 15 Hz", "De 200 a 400 Hz", "De 25 a 150 Hz"), 2,
                "Los gatos ronronean sobre todo cuando están contentos, aunque también lo hacen para calmarse si sienten dolor o estrés."));
        questions.add(new Question("CATS", "ES",
                "¿Qué raza de gato es conocida por tener orejas plegadas hacia delante debido a un gen dominante que afecta al cartílago?",
                List.of("Scottish Fold", "Maine Coon", "Ragdoll"), 0,
                "Prioriza siempre la salud animal y la adopción ética por encima de rasgos físicos extremos."));
        questions.add(new Question("CATS", "ES",
                "¿Cómo se llama el tercer párpado que se desplaza diagonalmente sobre el ojo del gato para protegerlo y lubricarlo?",
                List.of("Membrana nictitante", "Esclerótica", "Conjuntiva"), 0,
                "Si el tercer párpado permanece visible cuando el gato está despierto, acude al veterinario."));
        questions.add(new Question("CATS", "ES",
                "¿Qué raza de gato ostenta el récord Guinness como la raza de gato doméstico más larga?",
                List.of("Siamés", "Sphynx", "Maine Coon"), 2,
                "Los gatos grandes necesitan rascadores altos y robustos para poder estirar completamente su columna."));

        questions.add(new Question("BIRDS", "ES",
                "¿Qué fruta común contiene un compuesto llamado persina que es altamente tóxico para las aves de compañía?",
                List.of("Plátano", "Aguacate", "Arándano"), 1,
                "Nunca des aguacate, chocolate, cafeína ni cebolla a las aves: incluso pequeñas cantidades pueden ser mortales."));
        questions.add(new Question("BIRDS", "ES",
                "¿Cómo se llama el órgano vocal ubicado en la base de la tráquea de las aves que permite a los loros imitar el habla humana?",
                List.of("Laringe", "Faringe", "Siringe"), 2,
                "Hablar con suavidad a tu ave cada día le aporta enriquecimiento social, imite o no palabras."));
        questions.add(new Question("BIRDS", "ES",
                "¿Qué pequeño loro australiano es la especie de ave de compañía más popular del mundo?",
                List.of("El periquito común", "La ninfa (carolina)", "El agapornis"), 0,
                "Los periquitos son aves sociales de bandada que viven mucho mejor acompañados y con tiempo de vuelo fuera de la jaula."));
        questions.add(new Question("BIRDS", "ES",
                "¿Por qué los vapores de utensilios de cocina antiadherentes sobrecalentados (como el teflón) son mortales para las aves?",
                List.of("Paralizan al instante su aparato digestivo", "Las aves tienen un sistema respiratorio muy eficiente que absorbe rápidamente gases tóxicos", "Las partículas cubren sus plumas y causan hipotermia"), 1,
                "Evita sartenes con PTFE/PFOA, aerosoles y velas perfumadas cerca de las aves; usa acero inoxidable o hierro fundido."));
        questions.add(new Question("BIRDS", "ES",
                "¿Cómo están dispuestos los dedos de un loro para ayudarle a trepar y sujetar objetos?",
                List.of("Tres dedos hacia delante y uno hacia atrás", "Los cuatro dedos hacia delante", "Dos dedos hacia delante y dos hacia atrás (zigodáctilos)"), 2,
                "Ofrece perchas de madera natural de distintos diámetros para ejercitar sus patas zigodáctilas."));
        questions.add(new Question("BIRDS", "ES",
                "¿Cómo se llama la estructura carnosa y cerosa situada sobre el pico de periquitos y loros que suele indicar el sexo?",
                List.of("Cera (céreo)", "Barbilla", "Cresta"), 0,
                "Los cambios de color o textura en la cera de aves adultas pueden indicar alteraciones hormonales o de salud."));
        questions.add(new Question("BIRDS", "ES",
                "¿Qué especie de loro africano es famosa por tener la capacidad cognitiva de un niño pequeño y un vocabulario de cientos de palabras?",
                List.of("Loro del Senegal", "Loro gris africano (Yaco)", "Loro de Meyer"), 1,
                "Los loros muy inteligentes necesitan juegos de forrajeo e interacción diaria para evitar el picaje de plumas."));
        questions.add(new Question("BIRDS", "ES",
                "¿Cuál es la función principal de un hueso de sepia colocado dentro de la jaula de un ave?",
                List.of("Absorber el exceso de humedad de la jaula", "Servir como material para construir el nido", "Aportar calcio y ayudar a mantener el pico limado"), 2,
                "Ofrece siempre un hueso de sepia o bloque mineral para que el ave autorregule su consumo de calcio."));
        questions.add(new Question("BIRDS", "ES",
                "¿Cómo se llaman las plumas nuevas en crecimiento envueltas en una funda protectora de queratina?",
                List.of("Plumas de cañón (o de sangre)", "Plumón", "Plumas de contorno"), 0,
                "Las plumas en crecimiento son sensibles porque tienen riego sanguíneo; manipula con suavidad a las aves en muda."));
        questions.add(new Question("BIRDS", "ES",
                "¿Qué significa generalmente cuando un loro doméstico rechina suavemente el pico antes de irse a dormir?",
                List.of("Que sufre un dolor dental severo", "Que se siente seguro, relajado y contento", "Que está a punto de regurgitar por estrés"), 1,
                "El suave rechinar del pico a la hora de dormir es una señal clásica de que el ave se siente protegida."));
        questions.add(new Question("BIRDS", "ES",
                "¿Qué pequeño loro con cresta originario de Australia es conocido por silbar melodías y tener mejillas naranja brillante?",
                List.of("Cotorra del sol", "Loro Eclectus", "Ninfa (Nymphicus hollandicus)"), 2,
                "Las ninfas pueden vivir entre 15 y 25 años; adoptar un ave es un compromiso a largo plazo."));
        questions.add(new Question("BIRDS", "ES",
                "¿Cómo se llama la bolsa muscular cerca de la garganta del ave donde se almacena y ablanda temporalmente el alimento?",
                List.of("El buche", "La molleja", "La cloaca"), 0,
                "Cambia el agua fresca al menos una o dos veces al día para evitar proliferación bacteriana en el buche."));
        questions.add(new Question("BIRDS", "ES",
                "¿Por qué deben evitarse generalmente los espejos como juguete para aves solitarias como periquitos o ninfas?",
                List.of("Porque no ven su reflejo debido a su visión ultravioleta", "Porque el ave puede obsesionarse con su reflejo y sufrir estrés o problemas de conducta", "Porque el cristal daña su retina"), 1,
                "Sustituye los espejos por juguetes de madera, papel para desmenuzar y retos de búsqueda de alimento."));
        questions.add(new Question("BIRDS", "ES",
                "¿Qué especie de loro presenta un dimorfismo sexual extremo donde los machos son verde brillante y las hembras rojo y azul intenso?",
                List.of("Guacamayo escarlata", "Guacamayo azul y amarillo", "Loro Eclectus"), 2,
                "Los loros Eclectus tienen un tracto digestivo muy largo y requieren abundante fruta y verdura fresca."));
        questions.add(new Question("BIRDS", "ES",
                "¿Qué glándula ubicada cerca de la base de la cola produce el aceite que las aves usan para impermeabilizar sus plumas?",
                List.of("Glándula uropigial", "Glándula sebácea", "Glándula suprarrenal"), 0,
                "Ofrece bañeras poco profundas o pulverización suave con agua tibia para favorecer el cuidado del plumaje."));
        questions.add(new Question("BIRDS", "ES",
                "¿Cuántos años pueden llegar a vivir en cautividad grandes loros como guacamayos o cacatúas con buenos cuidados?",
                List.of("De 15 a 20 años", "De 50 a 80 años o más", "De 25 a 30 años"), 1,
                "Dado que viven décadas, los cuidadores responsables planifican su bienestar a muy largo plazo."));
        questions.add(new Question("BIRDS", "ES",
                "¿Qué pequeña ave cantora, originaria de las islas Macaronésicas, ha sido criada durante siglos por su capacidad de canto?",
                List.of("Diamante mandarín", "Gorrión de Java", "Canario doméstico"), 2,
                "Los canarios necesitan jaulas anchas y horizontales para poder volar entre perchas."));
        questions.add(new Question("BIRDS", "ES",
                "¿Cómo se llama el comportamiento de los loros que consiste en dilatar y contraer rápidamente la pupila para expresar emoción o alerta?",
                List.of("Flashing ocular (eye pinning)", "Balanceo de cabeza", "Chasquido de pico"), 0,
                "Observar el lenguaje corporal ayuda a respetar los límites y el bienestar del loro."));
        questions.add(new Question("BIRDS", "ES",
                "¿Por qué una dieta basada únicamente en semillas resulta poco saludable para la mayoría de loros domésticos?",
                List.of("Las semillas contienen toxinas naturales que dañan el hígado", "Es excesivamente rica en grasas y deficiente en vitaminas esenciales como la vitamina A y el calcio", "Los loros no pueden digerir la cáscara de las semillas"), 1,
                "Basa su dieta en pienso extrusionado formulado y verduras frescas, reservando las semillas como premio."));
        questions.add(new Question("BIRDS", "ES",
                "¿Qué especie de pequeño loro africano es famosa por formar vínculos de pareja muy estrechos y afectuosos?",
                List.of("Agapornis (inseparable)", "Cotorra argentina", "Lori"), 0,
                "Los agapornis son muy activos y curiosos; proporciónales juguetes seguros para roer y tiempo de vuelo supervisado."));

        repository.insertQuestions(questions);
    }
}