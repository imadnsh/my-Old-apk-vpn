.class public final LGS0$f;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LGS0;-><init>(Landroid/content/Context;Lte0;Lkotlin/jvm/functions/Function2;Lkn0;Lkotlin/jvm/functions/Function1;LHe0;LHe0;Lkotlin/jvm/functions/Function2;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic i:LGS0;


# direct methods
.method public constructor <init>(LGS0;)V
    .locals 0

    iput-object p1, p0, LGS0$f;->i:LGS0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, LGS0$f;->i:LGS0;

    iget-object v1, v0, LGS0;->e:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0}, LGS0;->f()Lln0;

    move-result-object v0

    check-cast v0, LKS0;

    iget-object v0, v0, LKS0;->u:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lfn0;

    return-object v0
.end method
