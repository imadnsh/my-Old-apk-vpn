.class public Lcom/facebook/imagepipeline/memory/AshmemMemoryChunkPool;
.super LhZ0;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/TargetApi;
    value = 0x1b
.end annotation

.annotation build LmV;
.end annotation


# direct methods
.method public constructor <init>(LlZ0;Lnq1;Loq1;)V
    .locals 0
    .annotation build LmV;
    .end annotation

    invoke-direct {p0, p1, p2, p3}, LhZ0;-><init>(LlZ0;Lnq1;Loq1;)V

    return-void
.end method


# virtual methods
.method public final b(I)Ljava/lang/Object;
    .locals 1

    new-instance v0, Lqi;

    invoke-direct {v0, p1}, Lqi;-><init>(I)V

    return-object v0
.end method
