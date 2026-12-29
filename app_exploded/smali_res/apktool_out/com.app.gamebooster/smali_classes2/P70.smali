.class public final enum LP70;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:LP70;

.field public static final enum c:LP70;

.field public static final d:Ljava/util/HashMap;

.field public static final synthetic e:[LP70;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LP70;

    const-string v1, "objectBoundingBox"

    const-string v2, "OBJECT_BOUNDING_BOX"

    const/4 v3, 0x0

    invoke-direct {v0, v2, v3, v1}, LP70;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, LP70;->b:LP70;

    new-instance v1, LP70;

    const/4 v2, 0x1

    const-string v4, "userSpaceOnUse"

    const-string v5, "USER_SPACE_ON_USE"

    invoke-direct {v1, v5, v2, v4}, LP70;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, LP70;->c:LP70;

    filled-new-array {v0, v1}, [LP70;

    move-result-object v0

    sput-object v0, LP70;->e:[LP70;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, LP70;->d:Ljava/util/HashMap;

    invoke-static {}, LP70;->values()[LP70;

    move-result-object v0

    array-length v1, v0

    :goto_0
    if-ge v3, v1, :cond_0

    aget-object v2, v0, v3

    sget-object v4, LP70;->d:Ljava/util/HashMap;

    iget-object v5, v2, LP70;->a:Ljava/lang/String;

    invoke-virtual {v4, v5, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LP70;->a:Ljava/lang/String;

    return-void
.end method

.method public static a(Ljava/lang/String;)LP70;
    .locals 2

    sget-object v0, LP70;->d:Ljava/util/HashMap;

    invoke-virtual {v0, p0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LP70;

    return-object p0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Unknown \'Unit\' Value: "

    invoke-static {v1, p0}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static valueOf(Ljava/lang/String;)LP70;
    .locals 1

    const-class v0, LP70;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LP70;

    return-object p0
.end method

.method public static values()[LP70;
    .locals 1

    sget-object v0, LP70;->e:[LP70;

    invoke-virtual {v0}, [LP70;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LP70;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LP70;->a:Ljava/lang/String;

    return-object v0
.end method
