package eu.quento.jobportal.service.abstraction;

import eu.quento.jobportal.model.request.CreateContactRequestDto;

public interface IContactService {
    Long createContact(CreateContactRequestDto request);
}
