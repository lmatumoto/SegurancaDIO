package dio.proposalmanagement.proposal.domain;

import java.util.UUID;

public record ProposalId(UUID id) {

    public ProposalId {
        if (id == null) {
            throw new IllegalArgumentException("id não pode ser nulo");
        }
    }
}
