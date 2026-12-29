.class public final LGS0$e;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LGS0;-><init>(Landroid/content/Context;Lte0;Lkotlin/jvm/functions/Function2;Lkn0;Lkotlin/jvm/functions/Function1;LHe0;LHe0;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# static fields
.field public static final i:LGS0$e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LGS0$e;

    invoke-direct {v0}, LGS0$e;-><init>()V

    sput-object v0, LGS0$e;->i:LGS0$e;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x2

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lln0;

    check-cast p2, Lgn0;

    const-string v0, "pp"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sender"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LBS0;->a:LBS0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, p2}, LBS0;->a(Lln0;Lgn0;)LoS0;

    move-result-object p1

    return-object p1
.end method
