.class public final Lqv;
.super LQF0;
.source "SourceFile"


# instance fields
.field public final f:Ljg1;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/16 v0, 0x15

    invoke-direct {p0, v0}, LQF0;-><init>(I)V

    new-instance v0, Ljg1;

    invoke-direct {v0}, Ljg1;-><init>()V

    iput-object v0, p0, Lqv;->f:Ljg1;

    return-void
.end method


# virtual methods
.method public final W(Lyh;LjW1;LuG1;LTf1;)V
    .locals 1

    iget-object v0, p0, Lqv;->f:Ljg1;

    invoke-virtual {v0, p1, p2, p3, p4}, Ljg1;->X(Lyh;LjW1;LuG1;LTf1;)V

    return-void
.end method
