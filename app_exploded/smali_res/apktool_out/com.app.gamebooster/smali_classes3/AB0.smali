.class public final LAB0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAQ1;


# static fields
.field public static final b:LAB0;

.field public static final c:Ljava/lang/String;


# instance fields
.field public final synthetic a:LPh;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LAB0;

    invoke-direct {v0}, LAB0;-><init>()V

    sput-object v0, LAB0;->b:LAB0;

    const-string v0, "kotlinx.serialization.json.JsonArray"

    sput-object v0, LAB0;->c:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, LTB0;->a:LTB0;

    invoke-static {v0}, Lbz0;->a(LyF0;)LUh;

    move-result-object v0

    iget-object v0, v0, LUh;->c:LiP0;

    check-cast v0, LPh;

    iput-object v0, p0, LAB0;->a:LPh;

    return-void
.end method


# virtual methods
.method public final b()LQF0;
    .locals 1

    iget-object v0, p0, LAB0;->a:LPh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LH12;->g:LH12;

    return-object v0
.end method

.method public final c()Z
    .locals 1

    iget-object v0, p0, LAB0;->a:LPh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    return v0
.end method

.method public final d(Ljava/lang/String;)I
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LAB0;->a:LPh;

    invoke-virtual {v0, p1}, LiP0;->d(Ljava/lang/String;)I

    move-result p1

    return p1
.end method

.method public final e()I
    .locals 1

    iget-object v0, p0, LAB0;->a:LPh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x1

    return v0
.end method

.method public final f(I)Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LAB0;->a:LPh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final g(I)Ljava/util/List;
    .locals 1

    iget-object v0, p0, LAB0;->a:LPh;

    invoke-virtual {v0, p1}, LiP0;->g(I)Ljava/util/List;

    sget-object p1, Ls00;->a:Ls00;

    return-object p1
.end method

.method public final getAnnotations()Ljava/util/List;
    .locals 1

    iget-object v0, p0, LAB0;->a:LPh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Ls00;->a:Ls00;

    return-object v0
.end method

.method public final h(I)LAQ1;
    .locals 1

    iget-object v0, p0, LAB0;->a:LPh;

    invoke-virtual {v0, p1}, LiP0;->h(I)LAQ1;

    move-result-object p1

    return-object p1
.end method

.method public final i()Ljava/lang/String;
    .locals 1

    sget-object v0, LAB0;->c:Ljava/lang/String;

    return-object v0
.end method

.method public final isInline()Z
    .locals 1

    iget-object v0, p0, LAB0;->a:LPh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    return v0
.end method

.method public final j(I)Z
    .locals 1

    iget-object v0, p0, LAB0;->a:LPh;

    invoke-virtual {v0, p1}, LiP0;->j(I)Z

    const/4 p1, 0x0

    return p1
.end method
