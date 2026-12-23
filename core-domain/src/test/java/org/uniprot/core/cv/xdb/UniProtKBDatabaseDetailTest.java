package org.uniprot.core.cv.xdb;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UniProtKBDatabaseDetailTest {
    private String name;
    private String displayName;
    private UniProtDatabaseCategory category;
    private UniProtDatabaseUriLinks uriLinks;
    private List<UniProtDatabaseAttribute> attributes;
    private String idMappingName;
    private String type;

    @BeforeEach
    void setUp() {
        String random = UUID.randomUUID().toString();
        this.name = "name-" + random;
        this.displayName = "displayName-" + random;
        this.category = UniProtDatabaseCategory.CHEMISTRY;
        this.uriLinks = new UniProtDatabaseUriLinks("uniprotKb-" + random, "publications-" + random);
        this.attributes =
                IntStream.range(0, 3)
                        .mapToObj(
                                i ->
                                        UniProtKBDatabaseAttributeTest.createDBXRefTypeAttribute(
                                                this.name, this.displayName, "attribute-" + random))
                        .collect(Collectors.toList());
        this.idMappingName = "idMappingName-" + random;
        this.type = "type-" + random;
    }

    @Test
    void testCreateObject() {
        UniProtDatabaseDetail dbType = createUniProtDatabaseDetail(false);
        assertNotNull(dbType);
        assertEquals(this.name, dbType.getName());
        assertEquals(this.displayName, dbType.getDisplayName());
        assertEquals(this.category, dbType.getCategory());
        assertEquals(this.uriLinks, dbType.getUriLinks());
        assertEquals(1, dbType.getAttributes().size());
        assertEquals("Description", dbType.getAttributes().get(0).getName());
        assertEquals("description", dbType.getAttributes().get(0).getXmlTag());
        Assertions.assertNull(dbType.getAttributes().get(0).getUriLink());
        assertEquals(this.idMappingName, dbType.getIdMappingName());
    }

    @Test
    void testCreateObjectWithAttrib() {
        UniProtDatabaseDetail dbType = createUniProtDatabaseDetail(true);
        assertNotNull(dbType);
        assertEquals(this.name, dbType.getName());
        assertEquals(this.displayName, dbType.getDisplayName());
        assertEquals(this.category, dbType.getCategory());
        assertEquals(this.uriLinks, dbType.getUriLinks());
        assertEquals(3, dbType.getAttributes().size());
        assertNull(dbType.getIdMappingName());
    }

    @Test
    void testValueEqual() {
        UniProtDatabaseDetail n1 = createUniProtDatabaseDetail(false);
        UniProtDatabaseDetail n2 = createUniProtDatabaseDetail(false);
        assertEquals(n1, n2);
        assertEquals(n1.hashCode(), n2.hashCode());
    }

    @Test
    void testRefEqual() {
        UniProtDatabaseDetail n1 = createUniProtDatabaseDetail(true);
        assertEquals(n1, n1);
        assertEquals(n1.hashCode(), n1.hashCode());
    }

    @Test
    void testEqualWithNull() {
        UniProtDatabaseDetail n1 = createUniProtDatabaseDetail(true);
        assertNotEquals(null, n1);
    }

    @Test
    void testValueNotEqual() {
        UniProtDatabaseDetail n1 = createUniProtDatabaseDetail(false);
        this.uriLinks = new UniProtDatabaseUriLinks(uriLinks.uniprotKb(), "different-publications");
        UniProtDatabaseDetail n2 = createUniProtDatabaseDetail(false);
        assertNotEquals(n1, n2);
    }

    @Test
    void testEqualWithUniProtDataTypeValue() {
        UniProtDatabaseDetail uniProtKB0 = createUniProtDatabaseDetailWithUniProtDataType(List.of("uniProtKB"));
        UniProtDatabaseDetail uniProtKB1 = createUniProtDatabaseDetailWithUniProtDataType(List.of("uniProtKB"));
        assertEquals(uniProtKB0, uniProtKB1);
    }

    @Test
    void testNotEqualWithUniProtDataTypeValue() {
        UniProtDatabaseDetail uniProtKB = createUniProtDatabaseDetailWithUniProtDataType(List.of("uniProtKB"));
        UniProtDatabaseDetail disease = createUniProtDatabaseDetailWithUniProtDataType(List.of("disease"));
        assertNotEquals(uniProtKB, disease);
    }

    @Test
    void testCreateWithUniProtDataTypeReturnsSameValue() {
        List<String> uniProtKBTypes = List.of("uniProtKB");
        UniProtDatabaseDetail uniProtKB = createUniProtDatabaseDetailWithUniProtDataType(uniProtKBTypes);
        assertSame(uniProtKB.getUniProtDataTypes(), uniProtKBTypes);
    }

    @Test
    void needDefaultConstructorForJsonDeserialization() {
        UniProtDatabaseDetail obj = new UniProtDatabaseDetail();
        assertNotNull(obj);
        assertEquals(1, obj.getAttributes().size());
        assertNull(obj.getLinkedReason());
        assertFalse(obj.isImplicit());
        assertNull(obj.getType());
    }

    @Test
    void testCreateObjectWithType() {
        UniProtDatabaseDetail dbDetails =
                new UniProtDatabaseDetail(
                        this.name,
                        this.displayName,
                        this.category,
                        this.uriLinks,
                        this.attributes,
                        false,
                        null,
                        this.idMappingName,
                        this.type);
        assertNotNull(dbDetails);
        assertEquals(this.type, dbDetails.getType());
    }

    private UniProtDatabaseDetail createUniProtDatabaseDetail(boolean passAttribute) {
        if (passAttribute) {
            return createUniProtDatabaseDetail(
                    this.name,
                    this.displayName,
                    this.category,
                    this.uriLinks,
                    this.attributes,
                    null);
        } else {
            return createUniProtDatabaseDetail(
                    this.name,
                    this.displayName,
                    this.category,
                    this.uriLinks,
                    null,
                    this.idMappingName);
        }
    }

    private UniProtDatabaseDetail createUniProtDatabaseDetailWithUniProtDataType(List<String> uniProtDatabaseDetail) {
        return new UniProtDatabaseDetail(
                name, displayName, category, uriLinks, attributes, false, null, idMappingName, null, uniProtDatabaseDetail);
    }

    static UniProtDatabaseDetail createUniProtDatabaseDetail(
            String name,
            String displayName,
            UniProtDatabaseCategory category,
            UniProtDatabaseUriLinks uriLinks,
            List<UniProtDatabaseAttribute> attributes,
            String idMappingName) {
        return new UniProtDatabaseDetail(
                name, displayName, category, uriLinks, attributes, false, null, idMappingName);
    }
}
