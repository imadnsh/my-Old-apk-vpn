.class public final LZB;
.super LOp;
.source "SourceFile"


# instance fields
.field public final d:Z


# direct methods
.method public constructor <init>(Ldm;Z)V
    .locals 0

    invoke-direct {p0, p1}, LOp;-><init>(Ldm;)V

    iput-boolean p2, p0, LZB;->d:Z

    return-void
.end method


# virtual methods
.method public final s(Ljava/lang/String;)V
    .locals 1

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, LZB;->d:Z

    if-eqz v0, :cond_0

    invoke-super {p0, p1}, LOp;->s(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-virtual {p0, p1}, LOp;->q(Ljava/lang/String;)V

    return-void
.end method
