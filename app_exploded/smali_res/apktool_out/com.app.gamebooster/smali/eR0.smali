.class public final LeR0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# static fields
.field public static final i:LeR0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LeR0;

    invoke-direct {v0}, LeR0;-><init>()V

    sput-object v0, LeR0;->i:LeR0;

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

    check-cast p1, LZQ0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
