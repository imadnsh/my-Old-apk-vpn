.class public final LuI1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lt40;


# direct methods
.method public constructor <init>(LXD0;)V
    .locals 2

    const-string v0, "klass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, LIF1;->a:LJF1;

    const-class v1, LTi2;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v0, Lbz2;

    const/16 v1, 0x16

    invoke-direct {v0, v1}, Lbz2;-><init>(I)V

    goto/16 :goto_0

    :cond_0
    const-class v1, Landroid/os/Bundle;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    new-instance v0, LTA1;

    const/16 v1, 0x15

    invoke-direct {v0, v1}, LTA1;-><init>(I)V

    goto/16 :goto_0

    :cond_1
    const-class v1, [I

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    new-instance v0, LX81;

    const/16 v1, 0x16

    invoke-direct {v0, v1}, LX81;-><init>(I)V

    goto/16 :goto_0

    :cond_2
    const-class v1, [F

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v0, LW81;

    const/16 v1, 0x16

    invoke-direct {v0, v1}, LW81;-><init>(I)V

    goto/16 :goto_0

    :cond_3
    const-class v1, [D

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    new-instance v0, LeZ;

    const/16 v1, 0x16

    invoke-direct {v0, v1}, LeZ;-><init>(I)V

    goto/16 :goto_0

    :cond_4
    const-class v1, [Z

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    new-instance v0, LZ81;

    const/16 v1, 0x15

    invoke-direct {v0, v1}, LZ81;-><init>(I)V

    goto/16 :goto_0

    :cond_5
    const-class v1, [B

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    new-instance v0, Lbz2;

    const/16 v1, 0x15

    invoke-direct {v0, v1}, Lbz2;-><init>(I)V

    goto/16 :goto_0

    :cond_6
    const-class v1, Ljava/net/URI;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    new-instance v0, LyV0;

    const/16 v1, 0x17

    invoke-direct {v0, v1}, LyV0;-><init>(I)V

    goto/16 :goto_0

    :cond_7
    const-class v1, Ljava/net/URL;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_8

    new-instance v0, LU81;

    const/16 v1, 0x17

    invoke-direct {v0, v1}, LU81;-><init>(I)V

    goto/16 :goto_0

    :cond_8
    const-class v1, Landroid/net/Uri;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_9

    new-instance v0, LW81;

    const/16 v1, 0x15

    invoke-direct {v0, v1}, LW81;-><init>(I)V

    goto :goto_0

    :cond_9
    const-class v1, Ljava/io/File;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a

    new-instance v0, LV81;

    const/16 v1, 0x16

    invoke-direct {v0, v1}, LV81;-><init>(I)V

    goto :goto_0

    :cond_a
    const-class v1, Lkotlin/Pair;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_b

    new-instance v0, LTA1;

    const/16 v1, 0x16

    invoke-direct {v0, v1}, LTA1;-><init>(I)V

    goto :goto_0

    :cond_b
    sget-object v1, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_c

    new-instance v0, LY81;

    const/16 v1, 0x16

    invoke-direct {v0, v1}, LY81;-><init>(I)V

    goto :goto_0

    :cond_c
    const-class v1, LZX;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_d

    new-instance v0, LyV0;

    const/16 v1, 0x16

    invoke-direct {v0, v1}, LyV0;-><init>(I)V

    goto :goto_0

    :cond_d
    const-class v1, Ljava/lang/Object;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_e

    new-instance v0, LX81;

    const/16 v1, 0x15

    invoke-direct {v0, v1}, LX81;-><init>(I)V

    goto :goto_0

    :cond_e
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_15

    invoke-static {p1}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v0

    const-class v1, Ljava/util/Map;

    invoke-virtual {v1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_f

    new-instance v0, LZ81;

    const/16 p1, 0x16

    invoke-direct {v0, p1}, LZ81;-><init>(I)V

    goto :goto_1

    :cond_f
    invoke-static {p1}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v0

    const-class v1, Ljava/lang/Enum;

    invoke-virtual {v1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_10

    new-instance v0, LU81;

    const/16 p1, 0x16

    invoke-direct {v0, p1}, LU81;-><init>(I)V

    goto :goto_1

    :cond_10
    invoke-static {p1}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v0

    const-class v1, LXD1;

    invoke-virtual {v1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_11

    new-instance v0, LeZ;

    const/16 p1, 0x17

    invoke-direct {v0, p1}, LeZ;-><init>(I)V

    goto :goto_1

    :cond_11
    invoke-static {p1}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v0

    const-class v1, Loy1;

    invoke-virtual {v1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_12

    new-instance v0, LwN;

    const/16 p1, 0x17

    invoke-direct {v0, p1}, LwN;-><init>(I)V

    goto :goto_1

    :cond_12
    invoke-static {p1}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v0

    const-class v1, [Ljava/lang/Object;

    invoke-virtual {v1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_13

    new-instance v0, LY81;

    const/16 p1, 0x15

    invoke-direct {v0, p1}, LY81;-><init>(I)V

    goto :goto_1

    :cond_13
    invoke-static {p1}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object p1

    const-class v0, Ljava/util/Collection;

    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p1

    if-eqz p1, :cond_14

    new-instance v0, LwN;

    const/16 p1, 0x16

    invoke-direct {v0, p1}, LwN;-><init>(I)V

    goto :goto_1

    :cond_14
    new-instance v0, Lbz2;

    const/16 p1, 0x16

    invoke-direct {v0, p1}, Lbz2;-><init>(I)V

    :cond_15
    :goto_1
    iput-object v0, p0, LuI1;->a:Lt40;

    return-void
.end method
