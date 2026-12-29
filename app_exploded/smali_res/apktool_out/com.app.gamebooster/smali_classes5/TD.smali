.class public final LTD;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic a:LVD;

.field public final synthetic b:Lzs1;


# direct methods
.method public constructor <init>(LVD;Lzs1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTD;->a:LVD;

    iput-object p2, p0, LTD;->b:Lzs1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, LTD;->a:LVD;

    invoke-virtual {v0, p1}, LVD;->c(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, LvE;

    invoke-virtual {v0}, LVD;->a()I

    move-result v0

    invoke-direct {p1, v0}, LvE;-><init>(I)V

    goto :goto_0

    :cond_0
    sget-object p1, LuE;->a:LuE;

    :goto_0
    iget-object v0, p0, LTD;->b:Lzs1;

    check-cast v0, Lws1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0, p1}, Lws1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
