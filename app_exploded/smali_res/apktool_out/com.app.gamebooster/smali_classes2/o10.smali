.class public final Lo10;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:Lo10;


# instance fields
.field public final a:Lee2;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    new-instance v0, Lo10;

    new-instance v1, Lee2;

    const/4 v6, 0x0

    const/16 v7, 0x7f

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v1 .. v7}, Lee2;-><init>(LJ50;LOV1;Lrv;Lqh2;Ljava/util/LinkedHashMap;I)V

    invoke-direct {v0, v1}, Lo10;-><init>(Lee2;)V

    sput-object v0, Lo10;->b:Lo10;

    return-void
.end method

.method public constructor <init>(Lee2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo10;->a:Lee2;

    return-void
.end method


# virtual methods
.method public final a(Lo10;)Lo10;
    .locals 8

    new-instance v0, Lo10;

    new-instance v1, Lee2;

    iget-object p1, p1, Lo10;->a:Lee2;

    iget-object v2, p1, Lee2;->a:LJ50;

    iget-object v3, p0, Lo10;->a:Lee2;

    if-nez v2, :cond_0

    iget-object v2, v3, Lee2;->a:LJ50;

    :cond_0
    iget-object v4, p1, Lee2;->b:LOV1;

    if-nez v4, :cond_1

    iget-object v4, v3, Lee2;->b:LOV1;

    :cond_1
    iget-object v5, p1, Lee2;->c:Lrv;

    if-nez v5, :cond_2

    iget-object v5, v3, Lee2;->c:Lrv;

    :cond_2
    iget-object v3, v3, Lee2;->e:Ljava/util/Map;

    iget-object p1, p1, Lee2;->e:Ljava/util/Map;

    invoke-static {v3, p1}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v6

    const/16 v7, 0x20

    move-object v3, v4

    move-object v4, v5

    const/4 v5, 0x0

    invoke-direct/range {v1 .. v7}, Lee2;-><init>(LJ50;LOV1;Lrv;Lqh2;Ljava/util/LinkedHashMap;I)V

    invoke-direct {v0, v1}, Lo10;-><init>(Lee2;)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, Lo10;

    if-eqz v0, :cond_0

    check-cast p1, Lo10;

    iget-object p1, p1, Lo10;->a:Lee2;

    iget-object v0, p0, Lo10;->a:Lee2;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, Lo10;->a:Lee2;

    invoke-virtual {v0}, Lee2;->hashCode()I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    sget-object v0, Lo10;->b:Lo10;

    invoke-virtual {p0, v0}, Lo10;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "EnterTransition.None"

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "EnterTransition: \nFade - "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lo10;->a:Lee2;

    iget-object v2, v1, Lee2;->a:LJ50;

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    invoke-virtual {v2}, LJ50;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_0

    :cond_1
    move-object v2, v3

    :goto_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ",\nSlide - "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, Lee2;->b:LOV1;

    if-eqz v2, :cond_2

    invoke-virtual {v2}, LOV1;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_1

    :cond_2
    move-object v2, v3

    :goto_1
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ",\nShrink - "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v1, Lee2;->c:Lrv;

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Lrv;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_2

    :cond_3
    move-object v1, v3

    :goto_2
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",\nScale - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
