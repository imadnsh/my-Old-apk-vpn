.class public final LVF;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# static fields
.field public static final i:LVF;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LVF;

    invoke-direct {v0}, LVF;-><init>()V

    sput-object v0, LVF;->i:LVF;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    check-cast p1, LYo0;

    const-string v0, "provider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-class v0, Lsm0;

    invoke-interface {p1, v0}, LYo0;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lsm0;

    sget-object v0, LBS0;->a:LBS0;

    new-instance v2, Lm;

    const/16 v1, 0xb

    invoke-direct {v2, p1, v1}, Lm;-><init>(Ljava/lang/Object;I)V

    new-instance v3, LU9;

    invoke-direct {v3}, LU9;-><init>()V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ldd1;

    const/16 v7, 0x1c

    const/4 v8, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v1 .. v8}, Ldd1;-><init>(Lpm0;Lkn0;IILSG;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v1
.end method
