.class public final LER1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# static fields
.field public static final i:LER1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LER1;

    invoke-direct {v0}, LER1;-><init>()V

    sput-object v0, LER1;->i:LER1;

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
    .locals 1

    check-cast p1, LZo0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, LZo0;->f()V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
