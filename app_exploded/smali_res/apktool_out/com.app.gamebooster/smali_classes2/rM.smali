.class public final LrM;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LsM;


# static fields
.field public static final a:LrM;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LrM;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LrM;->a:LrM;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Set;
    .locals 1

    sget-object v0, Ly00;->a:Ly00;

    return-object v0
.end method

.method public final b(Lo41;)LtF1;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public final c()Ljava/util/Set;
    .locals 1

    sget-object v0, Ly00;->a:Ly00;

    return-object v0
.end method

.method public final d()Ljava/util/Set;
    .locals 1

    sget-object v0, Ly00;->a:Ly00;

    return-object v0
.end method

.method public final e(Lo41;)LzF1;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public final f(Lo41;)Ljava/util/Collection;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, Ls00;->a:Ls00;

    return-object p1
.end method
