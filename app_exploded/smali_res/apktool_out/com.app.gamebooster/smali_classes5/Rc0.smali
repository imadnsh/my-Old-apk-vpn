.class public final LRc0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:LRc0;


# instance fields
.field public final a:LSc0;

.field public transient b:LRc0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LRc0;

    const-string v1, ""

    invoke-direct {v0, v1}, LRc0;-><init>(Ljava/lang/String;)V

    sput-object v0, LRc0;->c:LRc0;

    return-void
.end method

.method public constructor <init>(LSc0;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LRc0;->a:LSc0;

    return-void
.end method

.method public constructor <init>(LSc0;LRc0;)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, LRc0;->a:LSc0;

    .line 7
    iput-object p2, p0, LRc0;->b:LRc0;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const-string v0, "fqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, LSc0;

    invoke-direct {v0, p0, p1}, LSc0;-><init>(LRc0;Ljava/lang/String;)V

    iput-object v0, p0, LRc0;->a:LSc0;

    return-void
.end method


# virtual methods
.method public final a(Lo41;)LRc0;
    .locals 2

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LRc0;

    iget-object v1, p0, LRc0;->a:LSc0;

    invoke-virtual {v1, p1}, LSc0;->a(Lo41;)LSc0;

    move-result-object p1

    invoke-direct {v0, p1, p0}, LRc0;-><init>(LSc0;LRc0;)V

    return-object v0
.end method

.method public final b()LRc0;
    .locals 4

    iget-object v0, p0, LRc0;->b:LRc0;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, LRc0;->a:LSc0;

    invoke-virtual {v0}, LSc0;->c()Z

    move-result v1

    const-string v2, "root"

    if-nez v1, :cond_3

    new-instance v1, LRc0;

    iget-object v3, v0, LSc0;->c:LSc0;

    if-eqz v3, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, LSc0;->c()Z

    move-result v3

    if-nez v3, :cond_2

    invoke-virtual {v0}, LSc0;->b()V

    iget-object v3, v0, LSc0;->c:LSc0;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    :goto_0
    invoke-direct {v1, v3}, LRc0;-><init>(LSc0;)V

    iput-object v1, p0, LRc0;->b:LRc0;

    return-object v1

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final c(Lo41;)Z
    .locals 10

    const-string v0, "segment"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LRc0;->a:LSc0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v0, LSc0;->a:Ljava/lang/String;

    invoke-virtual {v0}, LSc0;->c()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    const/16 v2, 0x2e

    const/4 v4, 0x6

    invoke-static {v1, v2, v3, v4}, Lx12;->H0(Ljava/lang/CharSequence;CII)I

    move-result v2

    const/4 v4, -0x1

    if-ne v2, v4, :cond_1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    :cond_1
    move v6, v2

    invoke-virtual {p1}, Lo41;->b()Ljava/lang/String;

    move-result-object v8

    const-string p1, "asString(...)"

    invoke-static {v8, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result p1

    if-ne v6, p1, :cond_2

    iget-object v7, v0, LSc0;->a:Ljava/lang/String;

    const/4 v5, 0x0

    const/4 v9, 0x0

    const/4 v4, 0x0

    invoke-static/range {v4 .. v9}, LE12;->p0(IIILjava/lang/String;Ljava/lang/String;Z)Z

    move-result p1

    if-eqz p1, :cond_2

    const/4 p1, 0x1

    return p1

    :cond_2
    :goto_0
    return v3
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LRc0;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LRc0;

    iget-object p1, p1, LRc0;->a:LSc0;

    iget-object v1, p0, LRc0;->a:LSc0;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    return v2

    :cond_2
    return v0
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, LRc0;->a:LSc0;

    iget-object v0, v0, LSc0;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LRc0;->a:LSc0;

    invoke-virtual {v0}, LSc0;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
