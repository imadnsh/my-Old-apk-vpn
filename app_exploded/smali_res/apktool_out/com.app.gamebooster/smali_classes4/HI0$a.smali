.class public final synthetic LHI0$a;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LHI0;-><init>(Lte0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation


# static fields
.field public static final b:LHI0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LHI0$a;

    invoke-direct {v0}, LHI0$a;-><init>()V

    sput-object v0, LHI0$a;->b:LHI0$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 6

    const-string v4, "getDefault()Ljava/util/Locale;"

    const/4 v5, 0x0

    const/4 v1, 0x0

    const-class v2, Ljava/util/Locale;

    const-string v3, "getDefault"

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lbf0;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v0

    return-object v0
.end method
