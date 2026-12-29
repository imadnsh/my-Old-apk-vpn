.class public final Li60$a;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li60;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# static fields
.field public static final i:Li60$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Li60$a;

    invoke-direct {v0}, Li60$a;-><init>()V

    sput-object v0, Li60$a;->i:Li60$a;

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

    check-cast p1, LCB0;

    const-string v0, "$this$Json"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    iput-boolean v0, p1, LCB0;->c:Z

    const/4 v0, 0x0

    iput-boolean v0, p1, LCB0;->d:Z

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
