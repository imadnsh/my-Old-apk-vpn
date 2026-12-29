.class public final LGS0$c;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LGS0;-><init>(Landroid/content/Context;Lte0;Lkotlin/jvm/functions/Function2;Lkn0;Lkotlin/jvm/functions/Function1;LHe0;LHe0;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# static fields
.field public static final i:LGS0$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LGS0$c;

    invoke-direct {v0}, LGS0$c;-><init>()V

    sput-object v0, LGS0$c;->i:LGS0$c;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x3

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lln0;

    check-cast p2, Lfn0;

    check-cast p3, Lkn0;

    const-string v0, "pp"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "store"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "log"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LT9;

    invoke-static {p1, p2, p3}, LU51;->h(Lln0;Lfn0;Lkn0;)LLR0;

    move-result-object p1

    invoke-direct {v0, p1, p3}, LT9;-><init>(Len0;Lkn0;)V

    return-object v0
.end method
