import info.schnatterer.mobynamesgenerator.MobyNamesGenerator;

import java.util.Arrays;

public
class Candidate {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(Candidate.class);
    private final Blockchain blockchain;
    private final String name;

    public Candidate(Blockchain blockchain) {
        this.name = MobyNamesGenerator.getRandomName();
        this.blockchain = blockchain;
    }

    public int[] getHeader() {
        int[] header = new int[Blockchain.HEADER_LENGTH];
        for (int idx = 0; idx < header.length; idx++) {
            int next = (int) Math.min(Math.max(0, Math.round(Math.random() * 10)), 9);
            header[idx] = next;
        }
        log.trace("Generated header: {}", Arrays.toString(header));
        return header;
    }

    public String getName() {
        return name;
    }
}