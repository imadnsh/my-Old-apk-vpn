.class public final LGS0$h;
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

    iput-object p1, p0, LGS0$h;->i:LGS0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, LGS0$h;->i:LGS0;

    iget-object v1, v0, LGS0;->c:Lkotlin/jvm/functions/Function2;

    iget-object v2, v0, LGS0;->a:Landroid/content/Context;

    iget-object v0, v0, LGS0;->b:Lte0;

    invoke-interface {v1, v2, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lln0;

    return-object v0
.end method
