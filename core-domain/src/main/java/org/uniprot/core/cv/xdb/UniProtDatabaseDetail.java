package org.uniprot.core.cv.xdb;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class UniProtDatabaseDetail implements Serializable {

    private static final long serialVersionUID = 8751881513996820892L;

    public static final UniProtDatabaseAttribute DEFAULT_ATTRIBUTE =
            new UniProtDatabaseAttribute("Description", "description", null);
    private String name;
    private String displayName;
    private UniProtDatabaseCategory category;
    private List<String> uniProtDataTypes;
    private UniProtDatabaseUriLinks uriLinks;
    private List<UniProtDatabaseAttribute> attributes;

    private boolean implicit = false;
    private String linkedReason = null;
    private String idMappingName;
    private String type;

    UniProtDatabaseDetail() {
        this.attributes = new ArrayList<>();
        this.attributes.add(DEFAULT_ATTRIBUTE);
    }

    public UniProtDatabaseDetail(
            String name,
            String displayName,
            UniProtDatabaseCategory category,
            UniProtDatabaseUriLinks uriLinks,
            List<UniProtDatabaseAttribute> attributes,
            boolean implicit,
            String linkedReason,
            String idMappingName) {
        this(
                name,
                displayName,
                category,
                uriLinks,
                attributes,
                implicit,
                linkedReason,
                idMappingName,
                null);
    }

    public UniProtDatabaseDetail(
            String name,
            String displayName,
            UniProtDatabaseCategory category,
            UniProtDatabaseUriLinks uriLinks,
            List<UniProtDatabaseAttribute> attributes,
            boolean implicit,
            String linkedReason,
            String idMappingName,
            String type) {
        this(
                name,
                displayName,
                category,
                uriLinks,
                attributes,
                implicit,
                linkedReason,
                idMappingName,
                type,
                List.of());
    }

    public UniProtDatabaseDetail(
            String name,
            String displayName,
            UniProtDatabaseCategory category,
            UniProtDatabaseUriLinks uriLinks,
            List<UniProtDatabaseAttribute> attributes,
            boolean implicit,
            String linkedReason,
            String idMappingName,
            String type,
            List<String> uniProtDataTypes) {
        super();
        this.name = name;
        this.displayName = displayName;
        this.category = category;
        this.uriLinks = uriLinks;

        this.implicit = implicit;
        this.linkedReason = linkedReason;
        this.attributes = new ArrayList<>();
        if ((attributes != null) && !attributes.isEmpty()) this.attributes.addAll(attributes);
        else this.attributes.add(DEFAULT_ATTRIBUTE);
        this.idMappingName = idMappingName;
        this.type = type;
        this.uniProtDataTypes = uniProtDataTypes;
    }

    public String getName() {
        return name;
    }

    public String getDisplayName() {
        return displayName;
    }

    public UniProtDatabaseCategory getCategory() {
        return category;
    }

    public UniProtDatabaseUriLinks getUriLinks() {
        return uriLinks;
    }

    public List<UniProtDatabaseAttribute> getAttributes() {
        return attributes;
    }

    public boolean isImplicit() {
        return implicit;
    }

    public String getLinkedReason() {
        return linkedReason;
    }

    public String getIdMappingName() {
        return idMappingName;
    }

    public String getType() {
        return this.type;
    }

    public List<String> getUniProtDataTypes() {
        return uniProtDataTypes;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.attributes,
                this.category,
                this.displayName,
                this.name,
                this.uriLinks,
                this.implicit,
                this.linkedReason,
                this.idMappingName,
                this.type,
                this.uniProtDataTypes);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;

        UniProtDatabaseDetail other = (UniProtDatabaseDetail) obj;

        return Objects.equals(this.attributes, other.attributes)
                && Objects.equals(this.category, other.category)
                && Objects.equals(this.displayName, other.displayName)
                && Objects.equals(this.name, other.name)
                && Objects.equals(this.uriLinks, other.uriLinks)
                && Objects.equals(this.implicit, other.implicit)
                && Objects.equals(this.linkedReason, other.linkedReason)
                && Objects.equals(this.idMappingName, other.idMappingName)
                && Objects.equals(this.uniProtDataTypes, other.uniProtDataTypes)
                && Objects.equals(this.type, other.type);
    }
}
