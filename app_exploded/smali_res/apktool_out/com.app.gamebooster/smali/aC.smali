.class public final LaC;
.super LOp;
.source "SourceFile"


# instance fields
.field public final d:Z


# direct methods
.method public constructor <init>(Ldm;Z)V
    .locals 0

    invoke-direct {p0, p1}, LOp;-><init>(Ldm;)V

    iput-boolean p2, p0, LaC;->d:Z

    return-void
.end method


# virtual methods
.method public final m(B)V
    .locals 1

    iget-boolean v0, p0, LaC;->d:Z

    invoke-static {p1}, Lvh2;->a(B)Ljava/lang/String;

    move-result-object p1

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1}, LOp;->s(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-virtual {p0, p1}, LOp;->q(Ljava/lang/String;)V

    return-void
.end method

.method public final o(I)V
    .locals 1

    iget-boolean v0, p0, LaC;->d:Z

    invoke-static {p1}, Ljava/lang/Integer;->toUnsignedString(I)Ljava/lang/String;

    move-result-object p1

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1}, LOp;->s(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-virtual {p0, p1}, LOp;->q(Ljava/lang/String;)V

    return-void
.end method

.method public final p(J)V
    .locals 1

    iget-boolean v0, p0, LaC;->d:Z

    invoke-static {p1, p2}, Ljava/lang/Long;->toUnsignedString(J)Ljava/lang/String;

    move-result-object p1

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1}, LOp;->s(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-virtual {p0, p1}, LOp;->q(Ljava/lang/String;)V

    return-void
.end method

.method public final r(S)V
    .locals 1

    iget-boolean v0, p0, LaC;->d:Z

    invoke-static {p1}, Lqi2;->a(S)Ljava/lang/String;

    move-result-object p1

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1}, LOp;->s(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-virtual {p0, p1}, LOp;->q(Ljava/lang/String;)V

    return-void
.end method
