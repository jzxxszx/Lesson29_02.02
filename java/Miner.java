import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

public class Miner {

    private final static Logger log = LoggerFactory.getLogger(Miner.class);

    private static final int CANDIDATES_COUNT = 345;

    private static final int MINING_CYCLES_COUNT = 54321;

    public static void main(String[] args) {
        log.info("Starting a new JRE coin mining session!");
        Blockchain blockchain = new Blockchain();
        log.info("Created a blockchain");
        List<Candidate> candidateList = initCandidateList(blockchain);
        log.info("Created list of candidates");

        log.info("Running a mining cycle");
        Map<String, Integer> rewards = new HashMap<>();

        for (int cycle = 0; cycle < MINING_CYCLES_COUNT; cycle++) {
            log.debug("Starting mining cycle {}", cycle);
            for (Candidate candidate : candidateList) {
                log.trace("Starting candidate try {}", candidate.getName());
                int[] candidateHeader = candidate.getHeader();
                Optional<Blockchain.Block> maybeBlock = blockchain.checkHeader(candidate.getName(), candidateHeader);
                if (maybeBlock.isPresent()) {
                    Blockchain.Block block = maybeBlock.get();
                    rewards.put(candidate.getName(), block.getReward() + rewards.getOrDefault(candidate.getName(), 0));
                    log.info("Candidate {} win a reward", candidate.getName());
                } else {
                    log.trace("Candidate {} did not win", candidate.getName());
                }
            }
        }

        rewards.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .forEach(winner ->
                        log.info("Winner is {} with reward {}", winner.getKey(), winner.getValue())
                );
    }

    private static List<Candidate> initCandidateList(Blockchain blockchain) {
        List<Candidate> list = new ArrayList<>();
        for (int idx = 0; idx < Miner.CANDIDATES_COUNT; idx++) {
            list.add(new Candidate(blockchain));
        }
        return list;
    }
}