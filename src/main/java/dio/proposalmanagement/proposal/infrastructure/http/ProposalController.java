package dio.proposalmanagement.proposal.infrastructure.http;


import dio.proposalmanagement.auth.domain.UserRole;
import dio.proposalmanagement.auth.infrastructure.persistence.entity.User;
import dio.proposalmanagement.proposal.application.CreateProposalUser;
import dio.proposalmanagement.proposal.application.ListProposalUseCase;
import dio.proposalmanagement.proposal.application.list.AccessScope;
import dio.proposalmanagement.proposal.domain.Owner;
import dio.proposalmanagement.proposal.domain.OwnerId;
import dio.proposalmanagement.proposal.domain.ProposalRepository;
import dio.proposalmanagement.proposal.infrastructure.http.request.CreateProposalRequest;
import dio.proposalmanagement.proposal.infrastructure.http.response.ProposalResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/proposals")
public class ProposalController {

    private final CreateProposalUser createProposalUser;
    private final ListProposalUseCase listProposalUseCase;


    public ProposalController(CreateProposalUser createProposalUser, ListProposalUseCase listProposalUseCase) {
        this.createProposalUser = createProposalUser;
        this.listProposalUseCase = listProposalUseCase;
    }

    @PostMapping
    @PreAuthorize("hasRole('INFLUENCER')")
    public ProposalResponse createProposal(@RequestBody CreateProposalRequest request, @AuthenticationPrincipal User user) {

        var owner =  new Owner(new OwnerId(user.getId()), user.getUsername());
        var output = this.createProposalUser.execute(request.toInput(), owner);


        return ProposalResponse.from(output);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('INFLUENCER', 'BRAND')")
    public List<ProposalResponse> findAllProposals(@AuthenticationPrincipal User user) {
        var accessScope = getAccessScope(user.getRole());
        var ownerId = new OwnerId(user.getId());
        return listProposalUseCase.execute(accessScope, ownerId)
                .stream()
                .map(ProposalResponse::from)
                .toList();
    }

    private static AccessScope getAccessScope(UserRole role) {
        return switch (role) {
            case ROLE_INFLUENCER -> AccessScope.OWN;
            case ROLE_BRAND -> AccessScope.ALL;
        };

    }
}
