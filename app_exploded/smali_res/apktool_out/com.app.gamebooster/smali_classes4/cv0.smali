.class public final Lcv0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lid;


# instance fields
.field public final a:LaY;

.field public final b:J


# direct methods
.method public constructor <init>(LaY;J)V
    .locals 1

    sget-object v0, LaH1;->a:LaH1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcv0;->a:LaY;

    iput-wide p2, p0, Lcv0;->b:J

    return-void
.end method


# virtual methods
.method public final a(Lmf2;)Lmm2;
    .locals 3

    new-instance v0, LXU0;

    iget-object v1, p0, Lcv0;->a:LaY;

    invoke-interface {v1, p1}, LaY;->a(Lmf2;)Lom2;

    move-result-object p1

    sget-object v1, LaH1;->a:LaH1;

    iget-wide v1, p0, Lcv0;->b:J

    invoke-direct {v0, p1, v1, v2}, LXU0;-><init>(Lom2;J)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    instance-of v0, p1, Lcv0;

    if-eqz v0, :cond_0

    check-cast p1, Lcv0;

    iget-object v0, p1, Lcv0;->a:LaY;

    iget-object v1, p0, Lcv0;->a:LaY;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, LaH1;->a:LaH1;

    iget-wide v0, p1, Lcv0;->b:J

    iget-wide v2, p0, Lcv0;->b:J

    cmp-long p1, v0, v2

    if-nez p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 4

    iget-object v0, p0, Lcv0;->a:LaY;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    sget-object v1, LaH1;->a:LaH1;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-wide v2, p0, Lcv0;->b:J

    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    add-int/2addr v0, v1

    return v0
.end method
