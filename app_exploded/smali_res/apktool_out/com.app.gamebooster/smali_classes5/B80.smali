.class public final LB80;
.super LQF0;
.source "SourceFile"


# instance fields
.field public final f:Ljg1;

.field public final g:Ljg1;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/16 v0, 0x15

    invoke-direct {p0, v0}, LQF0;-><init>(I)V

    new-instance v0, Ljg1;

    invoke-direct {v0}, Ljg1;-><init>()V

    iput-object v0, p0, LB80;->f:Ljg1;

    new-instance v0, Ljg1;

    invoke-direct {v0}, Ljg1;-><init>()V

    iput-object v0, p0, LB80;->g:Ljg1;

    return-void
.end method
