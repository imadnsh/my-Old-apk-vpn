.class public final LV10;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lig2;


# instance fields
.field public final a:LW10;

.field public final b:[Ljava/lang/String;

.field public final c:Ljava/lang/String;


# direct methods
.method public varargs constructor <init>(LW10;[Ljava/lang/String;)V
    .locals 1

    const-string v0, "kind"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "formatParams"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV10;->a:LW10;

    iput-object p2, p0, LV10;->b:[Ljava/lang/String;

    sget-object v0, LG10;->a:[LG10;

    iget-object p1, p1, LW10;->a:Ljava/lang/String;

    array-length v0, p2

    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    array-length v0, p2

    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    invoke-static {p1, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const/4 p2, 0x1

    invoke-static {p1, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    const-string p2, "[Error type: %s]"

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LV10;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final b()Ljava/util/Collection;
    .locals 1

    sget-object v0, Ls00;->a:Ls00;

    return-object v0
.end method

.method public final c()Lzx;
    .locals 1

    sget-object v0, LX10;->a:LX10;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LX10;->c:LF10;

    return-object v0
.end method

.method public final d()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final e()LhI0;
    .locals 1

    sget-object v0, LvN;->f:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvN;

    return-object v0
.end method

.method public final getParameters()Ljava/util/List;
    .locals 1

    sget-object v0, Ls00;->a:Ls00;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LV10;->c:Ljava/lang/String;

    return-object v0
.end method
