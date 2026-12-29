.class public final Lk10;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:Leo1;

.field public final synthetic j:J

.field public final synthetic k:J

.field public final synthetic l:Lc3;


# direct methods
.method public constructor <init>(Leo1;JJLc3;)V
    .locals 0

    iput-object p1, p0, Lk10;->i:Leo1;

    iput-wide p2, p0, Lk10;->j:J

    iput-wide p4, p0, Lk10;->k:J

    iput-object p6, p0, Lk10;->l:Lc3;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    check-cast p1, Ldo1;

    iget-wide v0, p0, Lk10;->j:J

    const/16 v2, 0x20

    shr-long v3, v0, v2

    long-to-int v3, v3

    iget-wide v4, p0, Lk10;->k:J

    shr-long v6, v4, v2

    long-to-int v6, v6

    add-int/2addr v3, v6

    const-wide v6, 0xffffffffL

    and-long/2addr v0, v6

    long-to-int v0, v0

    and-long/2addr v4, v6

    long-to-int v1, v4

    add-int/2addr v0, v1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    int-to-long v3, v3

    shl-long v1, v3, v2

    int-to-long v3, v0

    and-long/2addr v3, v6

    or-long v0, v1, v3

    iget-object v2, p0, Lk10;->i:Leo1;

    invoke-static {p1, v2}, Ldo1;->a(Ldo1;Leo1;)V

    iget-wide v3, v2, Leo1;->e:J

    invoke-static {v0, v1, v3, v4}, Lyx0;->c(JJ)J

    move-result-wide v0

    const/4 p1, 0x0

    iget-object v3, p0, Lk10;->l:Lc3;

    invoke-virtual {v2, v0, v1, p1, v3}, Leo1;->q0(JFLkotlin/jvm/functions/Function1;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
