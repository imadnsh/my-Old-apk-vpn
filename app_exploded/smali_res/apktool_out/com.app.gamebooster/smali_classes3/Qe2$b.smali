.class public final LQe2$b;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQe2;->getValue()Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# static fields
.field public static final i:LQe2$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LQe2$b;

    invoke-direct {v0}, LQe2$b;-><init>()V

    sput-object v0, LQe2$b;->i:LQe2$b;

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
    .locals 1

    const-string v0, ""

    return-object v0
.end method
