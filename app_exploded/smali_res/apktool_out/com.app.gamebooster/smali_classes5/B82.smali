.class public final LB82;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final d:LPH1;


# instance fields
.field public final a:Lwd;

.field public final b:J

.field public final c:Lv92;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LNQ1;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LNQ1;-><init>(I)V

    new-instance v1, LT72;

    const/4 v2, 0x4

    invoke-direct {v1, v2}, LT72;-><init>(I)V

    new-instance v2, LPH1;

    invoke-direct {v2, v0, v1}, LPH1;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sput-object v2, LB82;->d:LPH1;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;JI)V
    .locals 1

    and-int/lit8 v0, p4, 0x1

    if-eqz v0, :cond_0

    .line 10
    const-string p1, ""

    :cond_0
    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_1

    .line 11
    sget-wide p2, Lv92;->b:J

    .line 12
    :cond_1
    new-instance p4, Lwd;

    invoke-direct {p4, p1}, Lwd;-><init>(Ljava/lang/String;)V

    const/4 p1, 0x0

    invoke-direct {p0, p4, p2, p3, p1}, LB82;-><init>(Lwd;JLv92;)V

    return-void
.end method

.method public constructor <init>(Lwd;JLv92;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LB82;->a:Lwd;

    .line 3
    iget-object v0, p1, Lwd;->b:Ljava/lang/String;

    .line 4
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    invoke-static {v0, p2, p3}, Lbv2;->m(IJ)J

    move-result-wide p2

    iput-wide p2, p0, LB82;->b:J

    if-eqz p4, :cond_0

    .line 5
    iget-wide p2, p4, Lv92;->a:J

    .line 6
    iget-object p1, p1, Lwd;->b:Ljava/lang/String;

    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    invoke-static {p1, p2, p3}, Lbv2;->m(IJ)J

    move-result-wide p1

    .line 8
    new-instance p3, Lv92;

    invoke-direct {p3, p1, p2}, Lv92;-><init>(J)V

    goto :goto_0

    :cond_0
    const/4 p3, 0x0

    .line 9
    :goto_0
    iput-object p3, p0, LB82;->c:Lv92;

    return-void
.end method

.method public static a(LB82;Lwd;JI)LB82;
    .locals 1

    and-int/lit8 v0, p4, 0x1

    if-eqz v0, :cond_0

    iget-object p1, p0, LB82;->a:Lwd;

    :cond_0
    and-int/lit8 v0, p4, 0x2

    if-eqz v0, :cond_1

    iget-wide p2, p0, LB82;->b:J

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    iget-object p4, p0, LB82;->c:Lv92;

    goto :goto_0

    :cond_2
    const/4 p4, 0x0

    :goto_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p0, LB82;

    invoke-direct {p0, p1, p2, p3, p4}, LB82;-><init>(Lwd;JLv92;)V

    return-object p0
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LB82;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LB82;

    iget-wide v3, p1, LB82;->b:J

    iget-wide v5, p0, LB82;->b:J

    invoke-static {v5, v6, v3, v4}, Lv92;->b(JJ)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, LB82;->c:Lv92;

    iget-object v3, p1, LB82;->c:Lv92;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, LB82;->a:Lwd;

    iget-object p1, p1, LB82;->a:Lwd;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    return v0

    :cond_2
    return v2
.end method

.method public final hashCode()I
    .locals 4

    iget-object v0, p0, LB82;->a:Lwd;

    invoke-virtual {v0}, Lwd;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    sget v2, Lv92;->c:I

    iget-wide v2, p0, LB82;->b:J

    invoke-static {v0, v1, v2, v3}, LMm1;->f(IIJ)I

    move-result v0

    iget-object v1, p0, LB82;->c:Lv92;

    if-eqz v1, :cond_0

    iget-wide v1, v1, Lv92;->a:J

    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    add-int/2addr v0, v1

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "TextFieldValue(text=\'"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LB82;->a:Lwd;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\', selection="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, LB82;->b:J

    invoke-static {v1, v2}, Lv92;->h(J)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", composition="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LB82;->c:Lv92;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
