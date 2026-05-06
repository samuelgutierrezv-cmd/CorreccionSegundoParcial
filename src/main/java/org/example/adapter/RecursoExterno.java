package org.example.adapter;

/**
 * Clase del proveedor externo con su propio formato.
 * SmartLibrary no controla ni puede modificar esta clase.
 */
public class RecursoExterno {

    private final String externalId;
    private final String resourceTitle;
    private final String resourceAuthor;
    private final long   sizeBytes;

    public RecursoExterno(String externalId, String resourceTitle,
                          String resourceAuthor, long sizeBytes) {
        this.externalId     = externalId;
        this.resourceTitle  = resourceTitle;
        this.resourceAuthor = resourceAuthor;
        this.sizeBytes      = sizeBytes;
    }

    public String getExternalId()      { return externalId; }
    public String getResourceTitle()   { return resourceTitle; }
    public String getResourceAuthor()  { return resourceAuthor; }
    public long   getSizeBytes()       { return sizeBytes; }
}
