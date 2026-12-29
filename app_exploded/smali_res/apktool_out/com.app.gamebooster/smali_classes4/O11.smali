.class public interface abstract LO11;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LM11;


# virtual methods
.method public bridge synthetic now()J
    .locals 2
    .annotation build LmV;
    .end annotation

    invoke-super {p0}, LM11;->now()J

    move-result-wide v0

    return-wide v0
.end method

.method public abstract synthetic nowNanos()J
    .annotation build LmV;
    .end annotation
.end method
