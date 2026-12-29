.class public final LoD$y;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LoD;->getSdkRemoteFeatureFlags()Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# static fields
.field public static final i:LoD$y;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LoD$y;

    invoke-direct {v0}, LoD$y;-><init>()V

    sput-object v0, LoD$y;->i:LoD$y;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    sget-object v0, Ls00;->a:Ls00;

    return-object v0
.end method
