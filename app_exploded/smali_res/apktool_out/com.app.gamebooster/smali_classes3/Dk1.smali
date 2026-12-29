.class public final synthetic LDk1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:LXk1;

.field public final synthetic c:LSG;


# direct methods
.method public synthetic constructor <init>(ZLXk1;LSG;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LDk1;->a:Z

    iput-object p2, p0, LDk1;->b:LXk1;

    iput-object p3, p0, LDk1;->c:LSG;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    check-cast p1, LYP1;

    iget-boolean v0, p0, LDk1;->a:Z

    iget-object v1, p0, LDk1;->b:LXk1;

    iget-object v2, p0, LDk1;->c:LSG;

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    new-instance v0, LEk1;

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v4}, LEk1;-><init>(LXk1;LSG;I)V

    sget-object v4, LWP1;->a:[LqF0;

    sget-object v4, LJP1;->y:LXP1;

    new-instance v5, Lz2;

    invoke-direct {v5, v3, v0}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v4, v5}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    new-instance v0, LEk1;

    const/4 v4, 0x1

    invoke-direct {v0, v1, v2, v4}, LEk1;-><init>(LXk1;LSG;I)V

    sget-object v1, LJP1;->A:LXP1;

    new-instance v2, Lz2;

    invoke-direct {v2, v3, v0}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v1, v2}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance v0, LEk1;

    const/4 v4, 0x2

    invoke-direct {v0, v1, v2, v4}, LEk1;-><init>(LXk1;LSG;I)V

    sget-object v4, LWP1;->a:[LqF0;

    sget-object v4, LJP1;->z:LXP1;

    new-instance v5, Lz2;

    invoke-direct {v5, v3, v0}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v4, v5}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    new-instance v0, LEk1;

    const/4 v4, 0x3

    invoke-direct {v0, v1, v2, v4}, LEk1;-><init>(LXk1;LSG;I)V

    sget-object v1, LJP1;->B:LXP1;

    new-instance v2, Lz2;

    invoke-direct {v2, v3, v0}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v1, v2}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
