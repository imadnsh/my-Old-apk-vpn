.class public final Lnn1$b;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lnn1;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# static fields
.field public static final i:Lnn1$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lnn1$b;

    invoke-direct {v0}, Lnn1$b;-><init>()V

    sput-object v0, Lnn1$b;->i:Lnn1$b;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    sget-object v0, Lre1;->a:Lre1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lre1;->e()LYo0;

    move-result-object v0

    const-class v1, LCo0;

    invoke-interface {v0, v1}, LYo0;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LCo0;

    return-object v0
.end method
