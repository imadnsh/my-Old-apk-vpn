.class public final LGS0$d;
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
.field public static final i:LGS0$d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LGS0$d;

    invoke-direct {v0}, LGS0$d;-><init>()V

    sput-object v0, LGS0$d;->i:LGS0$d;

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
    .locals 10

    check-cast p1, Lln0;

    check-cast p2, Lfn0;

    move-object v2, p3

    check-cast v2, Lkn0;

    const-string p3, "pp"

    invoke-static {p1, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "store"

    invoke-static {p2, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "log"

    invoke-static {v2, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LS9;

    invoke-static {p1, p2, v2}, LU51;->h(Lln0;Lfn0;Lkn0;)LLR0;

    move-result-object v1

    new-instance v9, LHS0;

    invoke-direct {v9, p1}, LHS0;-><init>(Lln0;)V

    const-wide/16 v3, 0x1388

    const-wide/16 v5, 0x7d0

    const-wide/16 v7, 0x2710

    invoke-direct/range {v0 .. v9}, LS9;-><init>(Len0;Lkn0;JJJLte0;)V

    return-object v0
.end method
